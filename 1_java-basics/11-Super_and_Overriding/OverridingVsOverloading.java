
// Create a Calculator superclass and a ScientificCalculator subclass.

class Calculator {
    public int calculate(int number) {
        return number * number;
    }
}

class ScientificCalculator extends Calculator {
    @Override
    public int calculate(int number) {
        return number*number*number;
    }

    public int calculate(int firstNumber, int secondNumber) {
        return firstNumber+secondNumber;
    }
}

public class OverridingVsOverloading {
    public static void main(String[] args) {
        ScientificCalculator sc = new ScientificCalculator();

        System.out.println("Cube: " + sc.calculate(3));
        System.out.println("Sum: " + sc.calculate(9, 6));
    }
}
