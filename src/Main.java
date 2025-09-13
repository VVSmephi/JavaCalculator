import Models.CalculatorState;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            CalculatorState calculatorState = new CalculatorState();

            try {
                System.out.printf("Введите первый операнд: ");
                String firstInput = scanner.next();
                calculatorState.setFirstOperand(Double.parseDouble(firstInput));

                System.out.printf("Введите оператор (+, -, *, /): ");
                String operatorInput = scanner.next();
                if (operatorInput.length() != 1) {
                    throw new IllegalArgumentException("Оператор должен быть одним символом");
                }
                calculatorState.setOperator(operatorInput.charAt(0));

                System.out.printf("Введите второй операнд: ");
                String secondInput = scanner.next();
                calculatorState.setSecondOperand(Double.parseDouble(secondInput));

                calculatorState.calculate();

                System.out.printf("Результат: %.2f %c %.2f = %.2f%n",
                        calculatorState.getFirstOperand(),
                        calculatorState.getOperator(),
                        calculatorState.getSecondOperand(),
                        calculatorState.getResult());

                System.out.printf("Хотите повторить ввод? Введите 'C' для повтора " +
                        "или 'S' для выхода: ");
                String input = scanner.next();
                if (input.equalsIgnoreCase("C")) {
                    calculatorState.reset();
                    continue;
                }
                if (input.equalsIgnoreCase("S")){
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите корректное число");
                scanner.nextLine();
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
        System.out.println("Программа завершена.");
    }
}
