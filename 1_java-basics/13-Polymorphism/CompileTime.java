
// Create a class named Calculator demonstrating method overloading.

class Calculator {
    public int add(int a, int b) {
        return a+b;
    }

    public int add(int a, int b, int c) {
        return a+b+c;
    }

    public double add(double a, double b) {
        return a+b;
    }
}

public class CompileTime {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Sum of two integers: " + calc.add(15, 15));
        System.out.println("Sum of three integers: " + calc.add(15, 15, 30));
        System.out.println("Sum of two decimals: " + calc.add(7.5, 8));

    }
}
