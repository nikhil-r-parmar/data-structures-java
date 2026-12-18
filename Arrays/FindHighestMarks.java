
// A teacher wants to find the student who scored the highest marks.

class Student {
    int rollNo;
    int marks;
}

public class FindHighestMarks {
    public static void main(String[] args) {
        Student[] students = new Student[4];
        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();
        students[3] = new Student();

        students[0].rollNo = 101;
        students[0].marks = 75;

        students[1].rollNo = 102;
        students[1].marks = 92;

        students[2].rollNo = 103;
        students[2].marks = 85;

        students[3].rollNo = 104;
        students[3].marks = 88;

        int higgestRollNo = 0, higgest = 0;
        System.out.println("Highest Marks Student: ");
        for (Student student : students) {
            if (higgest < student.marks) {
                higgest = student.marks;
                higgestRollNo = student.rollNo;
            }
        }
        System.out.println("Roll No: " + higgestRollNo);
        System.out.println("Marks: " + higgest);

    }
}
