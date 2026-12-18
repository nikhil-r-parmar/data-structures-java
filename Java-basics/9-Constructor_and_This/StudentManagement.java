
// A student record system uses constructor chaining to initialize student details. The given program contains two logical errors. Find and fix both.

class Student {
    private int rollNo;
    private int marks;

    Student() {
        this(100);
    }

    Student(int rollNo) {
        this(rollNo, 80);
    }

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getMarks() {
        return marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102);
        Student s3 = new Student(103, 95);

        System.out.println("Student 1: " + s1.getRollNo() + ", " + s1.getMarks());
        System.out.println("Student 2: " + s2.getRollNo() + ", " + s2.getMarks());
        System.out.println("Student 3: " + s3.getRollNo() + ", " + s3.getMarks());
    }
}