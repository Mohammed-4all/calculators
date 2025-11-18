class Calculator { 
 static double Calculate (double a, double b, String opeartion){
    String operation = opeartion.toLowerCase();
    if (operation.equals("add")) {
        return a + b;
    } else if (operation.equals("subtract")) {
        return a - b;
    } else if (operation.equals("multiply")) {
        return a * b;
    } else if (operation.equals("divide")) {
        if (b != 0) {
            return a / b;
        } else {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
    } else {
        throw new IllegalArgumentException("Invalid operation: " + operation);
    }
 }
}
 class CalculatorApp {
    public static void main(String[] args) {
        double num1 = 10;
        double num2 = 5;

        System.out.println("Addition: " + Calculator.Calculate(num1, num2, "add"));
        System.out.println("Subtraction: " + Calculator.Calculate(num1, num2, "subtract"));
        System.out.println("Multiplication: " + Calculator.Calculate(num1, num2, "multiply"));
        System.out.println("Division: " + Calculator.Calculate(num1, num2, "divide"));
    }
}