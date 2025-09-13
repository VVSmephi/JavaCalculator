package Functions;

import Interfaces.MathOperation;

import java.util.Map;

public class ArithmeticOperations {
    public static final MathOperation ADDITION = (a, b) -> a + b;
    public static final MathOperation SUBTRACTION = (a, b) -> a - b;
    public static final MathOperation MULTIPLICATION = (a, b) -> a * b;
    public static final MathOperation DIVISION = (a, b) -> {
        if (b == 0) throw new ArithmeticException("Деление на ноль");
        return a / b;
    };

    private static final Map<Character, MathOperation> OPERATIONS = Map.of(
            '+', ADDITION,
            '-', SUBTRACTION,
            '*', MULTIPLICATION,
            '/', DIVISION
    );

    public static MathOperation getOperation(char symbol) {
        MathOperation operation = OPERATIONS.get(symbol);
        if (operation == null) {
            throw new IllegalArgumentException("Неизвестный оператор: " + symbol);
        }
        return operation;
    }
}
