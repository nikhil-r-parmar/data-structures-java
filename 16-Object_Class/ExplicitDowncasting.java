// Create a Person superclass with a name field and constructor.

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    int rollNumber;

    Student(int roll, String name) {
        super(name);
        rollNumber = roll;
    }
}

public class ExplicitDowncasting {
    public static void main(String[] args) {
        
    }
}
