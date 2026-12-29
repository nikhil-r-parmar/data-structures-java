
// An interface can contain a default method with a method body.

interface Calculator {
    void add(int a, int b);

    static void showInfo() {
        System.out.println("Simple Calculator");
    }
}


class BasicCalculator implements Calculator {
    @Override
    public void add(int a, int b) {
        System.out.println("Addition: " + (a+b));
    }
}

public class StaticMethod {
    public static void main(String[] args) {
        BasicCalculator calc = new BasicCalculator();

        calc.add(10, 20);
        Calculator.showInfo();

    }    
}
