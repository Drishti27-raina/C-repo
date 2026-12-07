
class Calculator {
    
    void calculate(int a, int b) {
        System.out.println("Method called: (int, int) -> Result: " + (a + b));
    }

    
    void calculate(double a, double b) {
        System.out.println("Method called: (double, double) -> Result: " + (a + b));
    }


    void calculate(long a, long b) {
        System.out.println("Method called: (long, long) -> Result: " + (a + b));}

    void calculate(int a, double b) {
        System.out.println("Method called: (int, double) -> Result: " + (a + b));
    }
}

public class S3p2{
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        calc.calculate(10.0,20.7);
        calc.calculate(50L,90l);
        System.out.print("Testing (10, 20L): ");
        calc.calculate((long)10, 20L); 

        System.out.print("Testing (10, 20.5f): ");
        calc.calculate(10, 20.5f); 

        System.out.print("Testing (10, 20): ");
        calc.calculate(10, 20); 
    }
}



