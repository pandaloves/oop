package se.jensen.meiying.calculator;

// Skapa en enkel kalkylator med Java

public class Result {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        int add = calculator.add(3, 9);
        int subtract = calculator.subtract(6, 1);
        int multiply = calculator.multiply(4, 9);
        double divide = calculator.divide(9, 3);
        System.out.println("Add: " + add);
        System.out.println("Subtract: " + subtract);
        System.out.println("multiply: " + multiply);
        System.out.println("divide: " + divide);
    }
}
