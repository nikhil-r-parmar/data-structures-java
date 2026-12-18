
// A teacher wants to display student records and calculate the total marks of all students.

class Student {
    int rollNo;
    int marks;
}

public class TraverseArrayObject {
    public static void main(String[] args) {
        Student[] students = new Student[4];

        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();
        students[3] = new Student();

        students[0].rollNo = 101; 
        students[0].marks = 85;

        students[1].rollNo = 102;
        students[1].marks = 90;

        students[2].rollNo = 103;
        students[2].marks = 78;

        students[3].rollNo = 104;
        students[3].marks = 95;


        int sum = 0;
        for (int i=0; i<students.length; i++) {
            System.out.println("Roll No: " + students[i].rollNo + ", Marks: " + students[i].marks);
            sum += students[i].marks;
        }
        System.out.println("Total Marks: " + sum);

    }
}
