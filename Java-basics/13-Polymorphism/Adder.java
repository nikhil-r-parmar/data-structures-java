public class Adder {
    
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println("Sum: " + add(18, 45));
        System.out.println("Sum: " + add(18.77, 45.77));
    }
}
