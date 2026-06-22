package calculator;

public class Multiplication implements Operations{
    @Override
    public double execute(double a , double b){
        return a*b;
    }
    @Override
    public String getOperator(){
        return "*";
    }
}
