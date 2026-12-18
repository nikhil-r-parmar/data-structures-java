
// A lambda expression provides a shorter way to implement a functional interface.

@FunctionalInterface
interface Welcome {
    void greet();
}

public class Lambda {
    public static void main(String[] args) {
        Welcome wc = () -> System.out.println("Welcome to Java Lambdas");

        wc.greet();
    }
}
