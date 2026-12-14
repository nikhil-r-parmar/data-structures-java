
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

class Student extends Person {
    private int rollNumber;

    Student(String name, int rollNumber) {
        super(name);
        this.rollNumber = rollNumber;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + ", rollNumber=" + rollNumber + "'}";
    }
}

public class ToStringAccess {
    public static void main(String[] args) {
        
    }
}
