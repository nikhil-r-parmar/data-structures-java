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

class Teacher extends Person {
    String subject;

    Teacher(String subject, String name) {
        super(name);
        this.subject = subject;
    }
}

public class ExplicitDowncasting {
    public static void main(String[] args) {
        Student s = new Student(18, "Nikhil");
        Person p = s; // upercasting

        Student s2 = (Student) p; // downcasting

        System.out.println("Name: " + s2.name);
        System.out.println("Roll Number: " + s2.rollNumber);


    }
}
