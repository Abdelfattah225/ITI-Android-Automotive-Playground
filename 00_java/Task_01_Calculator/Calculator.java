import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        System.out.print("Helloooooooooooooo to Abdelfattah's Calculator :) \n");
        System.out.print("hint: the cal. handles +, -, *, / and % opeartions and press q if you want to quit anytime \n");
                System.out.print("############################################################################################## \n");

        while(true){
        Scanner sc = new Scanner(System.in);
        System.out.print("Plz enter 1st number: ");
        double num1 = sc.nextDouble();
        if(num1 == (double)'q') return;
        System.out.print("Plz enter 2nd number: ");
        double num2 = sc.nextDouble();
        if(num2 == (double)'q') return;
        System.out.print("Plz enter operator: ");
        char op = sc.next().charAt(0);
        if(op == 'q') return;

        double result = 0 ;
        switch(op){
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                result = num1 / num2;
                break;
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.print("Invalid operator");
        }
        System.out.println("Result: " + result);
        System.out.print("############################################################################################## \n");
        }        
        
    }
}