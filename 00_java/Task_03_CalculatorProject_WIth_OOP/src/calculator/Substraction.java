package calculator;

public class Substraction implements Operations{
    @Override
    public double execute(double a , double b){
        return a-b;
    }
    @Override
    public String getOperator(){
        return "-";
    }
}

