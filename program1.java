import java.util.Scanner;

class Calculator {
    double a;
    double b;
    String operation;

    // Constructor
    Calculator(double a, double b, String operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }

    // Method to perform calculation
    double calculate() {
        switch (operation.toLowerCase()) {
            case "add":
            case "+":
                return a + b;

            case "subtract":
            case "-":
                return a - b;

            case "multiply":
            case "*":
                return a * b;

            case "divide":
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Cannot divide by zero!");
                }
                return a / b;

            default:
                throw new IllegalArgumentException("Invalid operation type!");
        }
    }
}

public class program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String op = sc.next();

        Calculator calc = new Calculator(a, b, op);

        try {
            double result = calc.calculate();
            System.out.println("Result = " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
