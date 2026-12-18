

// A calculator provides a fixed operation to calculate the square of an integer.

class Calculator {
    static int square(int no) {
        return no * no;
    }
}

public class StaticMethod {
    public static void main(String[] args) {

        // We can call static method without creating objects and directly using class name.
        System.out.println("Square of 5: " + Calculator.square(5));
        System.out.println("Square of 8: " + Calculator.square(8));

    }
}
