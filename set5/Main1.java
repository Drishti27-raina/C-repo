class Calculator<T extends Number> {
    private T num1;
    private T num2;

    public Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void calculate() {
        double a = num1.doubleValue();
        double b = num2.doubleValue();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b == 0) {
            System.out.println("Division: Cannot divide by zero.");
        } else {
            System.out.println("Division: " + (a / b));
        }
    }
}

public class Main1 {
    public static void main(String[] args) {
        System.out.println("--- Integer Calculation ---");
        Calculator<Integer> intCalc = new Calculator<>(20, 5);
        intCalc.calculate();

        System.out.println("\n--- Double Calculation (with zero) ---");
        Calculator<Double> doubleCalc = new Calculator<>(15.5, 0.0);
        doubleCalc.calculate();
    }
}
