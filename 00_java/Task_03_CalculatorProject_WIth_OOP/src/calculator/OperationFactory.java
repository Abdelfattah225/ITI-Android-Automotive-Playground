package calculator;

import java.util.HashMap;
import java.util.Map;


public class OperationFactory {
    private static final Map<String, Operations> operations = new HashMap<>();
    static {
        operations.put("+", new Addition());
        operations.put("-", new Substraction());
        operations.put("*", new Multiplication());
        operations.put("/", new Division());
    }
    public static Operations getOperation(String op){
        return operations.get(op);
    }
}