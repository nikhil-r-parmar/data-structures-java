
// A teacher wants to identify students who passed and calculate the number of passed students.

class Student {
    int rollNo;
    int marks;
}

public class ArrayObjectConditions {
    public static void main(String[] args) {
        Student[] students = new Student[4];
        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();
        students[3] = new Student();

        students[0].rollNo = 101;
        students[0].marks = 35;

        students[1].rollNo = 102;
        students[1].marks = 75;

        students[2].rollNo = 103;
        students[2].marks = 40;

        students[3].rollNo = 104;
        students[3].marks = 28;

        int passed = 0;
        for (Student student : students) {
            String status = "FAIL";

            if (student.marks >= 40) {
                status = "PASS";
                passed++;
            }

            System.out.println("Roll No: " + (student.rollNo) + ", Status: " + status);
        }
        System.out.println("Total Passed Students: " + passed);

    }
}
