
// Create a student result program with clear names for all members.

class Student {
    private int rollNo;
    private int marks;
    private boolean hasPassed = false;
    static int totalStudents = 0;

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;

        if(this.marks >= 33) {
            hasPassed = true;
        }
        totalStudents++;
    }

    public void setRollNo(int rollNo)  {
        this.rollNo = rollNo;
    }

    public void setMarks(int marks) {
        this.marks = marks;
        if(this.marks >= 33) {
            hasPassed = true;
        } else {
            hasPassed = false;
        }
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getMarks() {
        return marks;
    }

    public boolean isPassed() {
        return hasPassed;
    }

}

public class SpecialCases {
    public static void main(String[] args) {
        Student student1 = new Student(101, 66);
        Student student2 = new Student(102, 90);

        student2.setRollNo(102);
        student2.setMarks(90);

        System.out.println("Roll No: " + student1.getRollNo());
        System.out.println("Marks: " + student1.getMarks());
        if(student1.isPassed()) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }

        System.out.println("\nRoll No: " + student2.getRollNo());
        System.out.println("Marks: " + student2.getMarks());
        if(student2.isPassed()) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }

        System.out.println("\nTotal Students: " + Student.totalStudents);
        
    }
}
