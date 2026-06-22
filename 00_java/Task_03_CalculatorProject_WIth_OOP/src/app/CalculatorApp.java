package app;
import calculator.OperationFactory;
import calculator.Operations;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter 2nd number: ");
        double num2 = sc.nextDouble();
        System.out.print("Enter Operator [+,-,*,/]: ");
        String op = sc.next();

        double result = 0;
        Operations operation = OperationFactory.getOperation(op);
        result = operation.execute(num1, num2);
        System.out.println("Result: " + result);
        sc.close();
    }
}