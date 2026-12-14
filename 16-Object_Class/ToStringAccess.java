
// Create a small university hierarchy where each object provides its own readable text representation.

class Person {
    protected String name;

    Person(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "'}";
    }
}



public class ToStringAccess {
    public static void main(String[] args) {
        
    }
}
