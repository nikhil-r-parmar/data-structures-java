
// Create a student record system using static members, encapsulation, constructors, and this.

class Student {
    static int totalStudents = 0;
    private int rollNo;
    private int marks;

    Student() {
        this(101, 75);
    }

    Student(int rollNo) {
        this(rollNo, 80);
    }

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
        totalStudents++;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getMarks() {
        return marks;
    }

    public static int getTotStu() {
        return totalStudents;
    }

}

public class StudentRecordSystem {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102);
        Student s3 = new Student(103, 95);

        System.out.println("Student 1: " + s1.getRollNo() + ", " + s1.getMarks());
        System.out.println("Student 2: " + s2.getRollNo() + ", " + s2.getMarks());
        System.out.println("Student 3: " + s3.getRollNo() + ", " + s3.getMarks());

        System.out.println("Total Students: " + Student.getTotStu());

    }
}
