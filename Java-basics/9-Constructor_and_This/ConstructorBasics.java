
// A constructor is a special member of a class.
// - Its name must be exactly the same as the class name.
// - It has no return type, not even void.
// - It runs automatically when an object is created using new.
// - It is used to initialize an object's data.
// - Each new object gets its constructor executed.

class Student {
    int rollNo;
    int marks;

    Student() {
        rollNo = 101;
        marks = 85;
    }

    public void displayDetails() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class ConstructorBasics {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.displayDetails();
        s2.displayDetails();
        
    }
}
