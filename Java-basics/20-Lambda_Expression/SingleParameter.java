
// A lambda can accept parameters.

@FunctionalInterface
interface NamePrinter {
    void printName(String name);
}

public class SingleParameter {
    public static void main(String[] args) {
        NamePrinter name = () -> System.out.println("Hello, " + name);

        name.printName("Nikhil");
    }
}
