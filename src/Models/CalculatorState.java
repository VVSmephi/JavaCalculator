package Models;

import Functions.ArithmeticOperations;
import Interfaces.MathOperation;

public class CalculatorState {
    private double firstOperand;
    private double secondOperand;

    private char operator;

    private double result;


    public Double getFirstOperand() {
        return firstOperand;
    }

    public void setFirstOperand(Double firstOperand) {
        this.firstOperand = firstOperand;
    }

    public Double getSecondOperand() {
        return secondOperand;
    }

    public void setSecondOperand(Double secondOperand) {
        this.secondOperand = secondOperand;
    }

    public char getOperator() {
        return operator;
    }

    public void setOperator(char operator) {
        this.operator = operator;
    }

    public Double getResult() {
        return result;
    }

    public void calculate() {
        MathOperation operation = ArithmeticOperations.getOperation(operator);
        this.result = operation.calculate(firstOperand, secondOperand);
    }

    public void reset(){
        this.firstOperand = 0;
        this.secondOperand = 0;
        this.result = 0;
    }
}
