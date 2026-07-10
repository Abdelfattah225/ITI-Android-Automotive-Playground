
package com.example.task2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Display
    TextView displayText;
    TextView resultText;

    // The expression being built
    StringBuilder inputBuffer = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find display views
        displayText = findViewById(R.id.displayText);
        resultText = findViewById(R.id.resultText);

        // Find all buttons
        MaterialButton btn0 = findViewById(R.id.btn0);
        MaterialButton btn1 = findViewById(R.id.btn1);
        MaterialButton btn2 = findViewById(R.id.btn2);
        MaterialButton btn3 = findViewById(R.id.btn3);
        MaterialButton btn4 = findViewById(R.id.btn4);
        MaterialButton btn5 = findViewById(R.id.btn5);
        MaterialButton btn6 = findViewById(R.id.btn6);
        MaterialButton btn7 = findViewById(R.id.btn7);
        MaterialButton btn8 = findViewById(R.id.btn8);
        MaterialButton btn9 = findViewById(R.id.btn9);
        MaterialButton btnDot = findViewById(R.id.btnDot);
        MaterialButton btnAdd = findViewById(R.id.btnAdd);
        MaterialButton btnSub = findViewById(R.id.btnSub);
        MaterialButton btnMul = findViewById(R.id.btnMul);
        MaterialButton btnDiv = findViewById(R.id.btnDiv);
        MaterialButton btnParenOpen = findViewById(R.id.btnParenOpen);
        MaterialButton btnParenClose = findViewById(R.id.btnParenClose);
        MaterialButton btnClear = findViewById(R.id.btnClear);
        MaterialButton btnDelete = findViewById(R.id.btnDelete);
        MaterialButton btnEquals = findViewById(R.id.btnEquals);

        // One shared handler for all input buttons
        View.OnClickListener inputHandler = v -> {
            MaterialButton b = (MaterialButton) v;
            inputBuffer.append(b.getText().toString());
            resultText.setText("");
            refreshDisplay();
        };

        // Attach to all input buttons
        btn0.setOnClickListener(inputHandler);
        btn1.setOnClickListener(inputHandler);
        btn2.setOnClickListener(inputHandler);
        btn3.setOnClickListener(inputHandler);
        btn4.setOnClickListener(inputHandler);
        btn5.setOnClickListener(inputHandler);
        btn6.setOnClickListener(inputHandler);
        btn7.setOnClickListener(inputHandler);
        btn8.setOnClickListener(inputHandler);
        btn9.setOnClickListener(inputHandler);
        btnDot.setOnClickListener(inputHandler);
        btnAdd.setOnClickListener(inputHandler);
        btnSub.setOnClickListener(inputHandler);
        btnMul.setOnClickListener(inputHandler);
        btnDiv.setOnClickListener(inputHandler);
        btnParenOpen.setOnClickListener(inputHandler);
        btnParenClose.setOnClickListener(inputHandler);

        // Delete last character
        btnDelete.setOnClickListener(v -> {
            if (inputBuffer.length() > 0) {
                inputBuffer.deleteCharAt(inputBuffer.length() - 1);
                resultText.setText("");
                refreshDisplay();
            }
        });

        // Clear everything
        btnClear.setOnClickListener(v -> {
            inputBuffer.setLength(0);
            displayText.setText("");
            resultText.setText("");
        });

        // Evaluate
        btnEquals.setOnClickListener(v -> {
            if (inputBuffer.length() == 0) return;

            String answer = evaluate(inputBuffer.toString());

            if (answer.equals("Error")) {
                resultText.setText("Error");
            } else {
                try {
                    double val = Double.parseDouble(answer);
                    if (val == Math.floor(val)) {
                        resultText.setText(String.valueOf((long) val));
                    } else {
                        resultText.setText(answer);
                    }
                } catch (NumberFormatException e) {
                    resultText.setText("Error");
                }
            }
        });
    }

    // Update the display text
    private void refreshDisplay() {
        displayText.setText(inputBuffer.toString());
    }

    // ==================== Expression Evaluator ====================
    // Uses a simple recursive descent parser
    // grammar:
    //   expression = term (('+' | '-') term)*
    //   term       = factor (('*' | '/') factor)*
    //   factor     = number | '(' expression ')'

    private int pos;
    private String expr;

    private String evaluate(String input) {
        try {
            expr = input.replaceAll("\\s+", "");
            pos = 0;
            double result = parseExpression();

            if (pos < expr.length()) return "Error";
            if (Double.isInfinite(result) || Double.isNaN(result)) return "Error";

            return String.valueOf(result);
        } catch (Exception e) {
            return "Error";
        }
    }

    private double parseExpression() {
        double left = parseTerm();

        while (pos < expr.length()) {
            char op = expr.charAt(pos);
            if (op == '+') {
                pos++;
                left += parseTerm();
            } else if (op == '-') {
                pos++;
                left -= parseTerm();
            } else {
                break;
            }
        }
        return left;
    }

    private double parseTerm() {
        double left = parseFactor();

        while (pos < expr.length()) {
            char op = expr.charAt(pos);
            if (op == '*') {
                pos++;
                left *= parseFactor();
            } else if (op == '/') {
                pos++;
                left /= parseFactor();
            } else {
                break;
            }
        }
        return left;
    }

    private double parseFactor() {
        if (pos < expr.length() && expr.charAt(pos) == '(') {
            pos++; // skip '('
            double val = parseExpression();
            if (pos < expr.length() && expr.charAt(pos) == ')') {
                pos++; // skip ')'
            }
            return val;
        }

        // Handle negative numbers
        if (pos < expr.length() && expr.charAt(pos) == '-') {
            pos++;
            return -parseFactor();
        }
        if (pos < expr.length() && expr.charAt(pos) == '+') {
            pos++;
            return parseFactor();
        }

        // Read the number
        int start = pos;
        while (pos < expr.length() && (Character.isDigit(expr.charAt(pos)) || expr.charAt(pos) == '.')) {
            pos++;
        }

        if (start == pos) throw new RuntimeException("No number found");

        return Double.parseDouble(expr.substring(start, pos));
    }
}
