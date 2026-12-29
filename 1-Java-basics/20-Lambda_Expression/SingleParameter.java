
// A lambda can accept parameters.

@FunctionalInterface
interface NamePrinter {
    void printName(String name);
}

public class SingleParameter {
    public static void main(String[] args) {
        NamePrinter printer = name -> System.out.println("Hello, " + name);

        printer.printName("Nikhil");
    }
}
