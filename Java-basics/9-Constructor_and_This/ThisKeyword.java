
// Until now, we used different parameter names and field names.
// Java's this keyword refers to the current object.
// When a constructor parameter and an instance variable have the same name, this.fieldName refers to the current object's field.

class Student {
    int rollNo;
    int marks;

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("Student RollNO: " + rollNo);
        System.out.println("Student Marks: " + marks);
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Student s1 = new Student(101, 85);
        Student s2 = new Student(102, 90);

        s1.displayDetails();
        s2.displayDetails();
        
    }
}
