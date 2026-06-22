package calculator;

public class Division implements Operations{
    @Override
    public double execute(double a , double b){
        if(b==0){
            throw new ArithmeticException("Division by Zero\n");

        }
        return a/b;
    }
    @Override
    public String getOperator(){
        return "/";
    }
}