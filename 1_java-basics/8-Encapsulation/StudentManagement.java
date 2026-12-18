

// program to debug.

class Student {
    static int totalStudents = 0;
    private int rollNo;
    private int marks;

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

    public static int getTotalStudents() {
        return totalStudents;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Student s1 = new Student(101, 85);
        Student s2 = new Student(102, 90);

        System.out.println("Roll No: " + s1.getRollNo());
        System.out.println("Marks: " + s1.getMarks());

        System.out.println("Roll No: " + s2.getRollNo());
        System.out.println("Marks: " + s2.getMarks());

        System.out.println("Total Students: " + Student.getTotalStudents());
    }
}
