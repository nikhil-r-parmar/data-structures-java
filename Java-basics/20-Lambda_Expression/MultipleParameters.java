
// A lambda can accept multiple parameters.

@FunctionalInterface
interface Addition {
    int calculate(int a, int b);
}

public class MultipleParameters {
    public static void main(String[] args) {
        Addition add = (a, b) -> a+b;

        System.out.println("Sum: " + add.calculate(25, 15));
    }
}
