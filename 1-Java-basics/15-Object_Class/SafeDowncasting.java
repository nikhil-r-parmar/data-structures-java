
// - Downcasting without checking the actual object type can cause ClassCastException.
// - instanceof checks whether an object belongs to a particular class or its subclass.
// - It returns true or false.
// - Use it before downcasting when the object's actual type is uncertain.
// - null instanceof Student returns false.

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

public class SafeDowncasting {
    public static void main(String[] args) {
        Student s = new Student(18,"Nikhil");
        Teacher t = new Teacher("Java", "Niita Desai");

        Person[] p = {s, t};

        for(Person person : p) {
            if(person instanceof Student) {
                Student student = (Student) person;

                System.out.println("Student: " + student.name + ", Roll Number: " + student.rollNumber);
            } else {

                System.out.println("Teacher: " + t.name + ", Subject: " + t.subject);
            }
        }

    }
}
