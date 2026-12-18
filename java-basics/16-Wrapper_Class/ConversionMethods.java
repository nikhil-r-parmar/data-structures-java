
// Create a program demonstrating wrapper conversion methods.

public class ConversionMethods {
    public static void main(String[] args) {
        System.out.println("Parsed int: " + Integer.parseInt("250"));
        System.out.println("Parsed Double: " + Double.parseDouble("45.75"));
        System.out.println("Integer Object: " + Integer.valueOf("500"));
        System.out.println("Integer to String: " + Integer.toString(18));

        System.out.println("Integer MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Integer MIN_VALUE: " + Integer.MAX_VALUE);

        System.out.println("Double MIN_VALUE: " + Double.MIN_VALUE);
        System.out.println("Double MIN_VALUE: " + Double.MAX_VALUE);

    }
}
