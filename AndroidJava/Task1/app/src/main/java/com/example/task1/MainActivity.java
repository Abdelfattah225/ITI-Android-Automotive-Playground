package com.example.task1;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    // Inputs
    TextInputLayout experienceBox;
    TextInputEditText experienceInput;
    TextInputLayout roleBox;
    AutoCompleteTextView roleSpinner;
    TextInputLayout locationBox;
    AutoCompleteTextView locationSpinner;

    // Action
    MaterialButton calcButton;

    // Output
    TextView payValue;
    TextView payNote;

    // Dropdown data
    private static final String[] roles = {
            "Mobile Developer", "Backend Engineer", "Frontend Engineer",
            "Data Scientist", "Security Analyst", "Cloud Architect"
    };

    private static final String[] locations = {
            "Egypt", "Canada", "Germany", "Saudi Arabia", "India",
            "Singapore", "Sweden", "Brazil", "South Africa"
    };

    // Pay table: location -> (role -> base pay)
    private Map<String, Map<String, Integer>> payTable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Connect views
        experienceBox = findViewById(R.id.experienceBox);
        experienceInput = findViewById(R.id.experienceInput);
        roleBox = findViewById(R.id.roleBox);
        roleSpinner = findViewById(R.id.roleSpinner);
        locationBox = findViewById(R.id.locationBox);
        locationSpinner = findViewById(R.id.locationSpinner);
        calcButton = findViewById(R.id.calcButton);
        payValue = findViewById(R.id.payValue);
        payNote = findViewById(R.id.payNote);

        // Fill dropdowns
        roleSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, roles));
        locationSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, locations));

        // Auto-open dropdown on focus
        roleSpinner.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) { hideKeyboard(); roleSpinner.showDropDown(); }
        });
        locationSpinner.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) { hideKeyboard(); locationSpinner.showDropDown(); }
        });

        // Build pay data
        buildPayTable();

        // Button action
        calcButton.setOnClickListener(v -> estimatePay());
    }

    // ==================== Helpers ====================

    private void hideKeyboard() {
        View view = getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private boolean checkExperience() {
        String text = experienceInput.getText().toString().trim();
        if (text.isEmpty()) {
            experienceBox.setError("Experience is required");
            return false;
        }
        return true;
    }

    private boolean checkRole() {
        if (roleSpinner.getText().toString().trim().isEmpty()) {
            roleBox.setError("Select a role");
            return false;
        }
        return true;
    }

    private boolean checkLocation() {
        if (locationSpinner.getText().toString().trim().isEmpty()) {
            locationBox.setError("Select a location");
            return false;
        }
        return true;
    }

    private int readExperience() {
        String text = experienceInput.getText().toString().trim();
        try {
            int years = Integer.parseInt(text);
            if (years < 0 || years > 40) {
                experienceBox.setError("Enter 0 to 40");
                return -1;
            }
            return years;
        } catch (NumberFormatException e) {
            experienceBox.setError("Not a valid number");
            return -1;
        }
    }

    private int getBasePay(String location, String role) {
        Map<String, Integer> map = payTable.get(location);
        if (map == null || !map.containsKey(role)) return -1;
        return map.get(role);
    }

    private void resetForm() {
        experienceBox.setError(null);
        roleBox.setError(null);
        locationBox.setError(null);
        payValue.setText("$0");
        payNote.setText("Fill the form above and tap Estimate Pay");
    }

    // ==================== Main logic ====================

    private void estimatePay() {
        hideKeyboard();
        resetForm();

        if (!checkExperience() || !checkRole() || !checkLocation()) return;

        int years = readExperience();
        if (years == -1) return;

        String role = roleSpinner.getText().toString().trim();
        String location = locationSpinner.getText().toString().trim();

        int base = getBasePay(location, role);
        if (base == -1) {
            payValue.setText("$0");
            payNote.setText("No data for " + role + " in " + location);
            return;
        }

        // 5% increase per year of experience
        double boost = 1.0 + (years * 0.05);
        int finalPay = (int) (base * boost);

        payValue.setText("$" + String.format("%,d", finalPay));
        payNote.setText("For " + years + " yrs as " + role + " in " + location);
    }

    // ==================== Pay data ====================

    private void buildPayTable() {
        payTable = new HashMap<>();

        Map<String, Integer> egypt = new HashMap<>();
        egypt.put("Mobile Developer", 15000);
        egypt.put("Backend Engineer", 16000);
        egypt.put("Frontend Engineer", 13000);
        egypt.put("Data Scientist", 20000);
        egypt.put("Security Analyst", 14000);
        egypt.put("Cloud Architect", 22000);
        payTable.put("Egypt", egypt);

        Map<String, Integer> canada = new HashMap<>();
        canada.put("Mobile Developer", 95000);
        canada.put("Backend Engineer", 105000);
        canada.put("Frontend Engineer", 90000);
        canada.put("Data Scientist", 120000);
        canada.put("Security Analyst", 100000);
        canada.put("Cloud Architect", 140000);
        payTable.put("Canada", canada);

        Map<String, Integer> germany = new HashMap<>();
        germany.put("Mobile Developer", 72000);
        germany.put("Backend Engineer", 82000);
        germany.put("Frontend Engineer", 68000);
        germany.put("Data Scientist", 90000);
        germany.put("Security Analyst", 78000);
        germany.put("Cloud Architect", 100000);
        payTable.put("Germany", germany);

        Map<String, Integer> ksa = new HashMap<>();
        ksa.put("Mobile Developer", 80000);
        ksa.put("Backend Engineer", 90000);
        ksa.put("Frontend Engineer", 75000);
        ksa.put("Data Scientist", 95000);
        ksa.put("Security Analyst", 85000);
        ksa.put("Cloud Architect", 120000);
        payTable.put("Saudi Arabia", ksa);

        Map<String, Integer> india = new HashMap<>();
        india.put("Mobile Developer", 25000);
        india.put("Backend Engineer", 30000);
        india.put("Frontend Engineer", 22000);
        india.put("Data Scientist", 35000);
        india.put("Security Analyst", 28000);
        india.put("Cloud Architect", 40000);
        payTable.put("India", india);

        Map<String, Integer> singapore = new HashMap<>();
        singapore.put("Mobile Developer", 85000);
        singapore.put("Backend Engineer", 95000);
        singapore.put("Frontend Engineer", 78000);
        singapore.put("Data Scientist", 110000);
        singapore.put("Security Analyst", 90000);
        singapore.put("Cloud Architect", 130000);
        payTable.put("Singapore", singapore);

        Map<String, Integer> sweden = new HashMap<>();
        sweden.put("Mobile Developer", 70000);
        sweden.put("Backend Engineer", 80000);
        sweden.put("Frontend Engineer", 65000);
        sweden.put("Data Scientist", 88000);
        sweden.put("Security Analyst", 75000);
        sweden.put("Cloud Architect", 105000);
        payTable.put("Sweden", sweden);

        Map<String, Integer> brazil = new HashMap<>();
        brazil.put("Mobile Developer", 40000);
        brazil.put("Backend Engineer", 45000);
        brazil.put("Frontend Engineer", 38000);
        brazil.put("Data Scientist", 52000);
        brazil.put("Security Analyst", 42000);
        brazil.put("Cloud Architect", 60000);
        payTable.put("Brazil", brazil);

        Map<String, Integer> sa = new HashMap<>();
        sa.put("Mobile Developer", 45000);
        sa.put("Backend Engineer", 50000);
        sa.put("Frontend Engineer", 42000);
        sa.put("Data Scientist", 58000);
        sa.put("Security Analyst", 48000);
        sa.put("Cloud Architect", 65000);
        payTable.put("South Africa", sa);
    }
}
