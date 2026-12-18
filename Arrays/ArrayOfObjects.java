
// A school wants to store information about three students using an array of objects.

class Student {
    int rollNo;
    int marks;
}

public class ArrayOfObjects {
    public static void main(String[] args) {
        Student[] students = new Student[3];

        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();

        students[0].rollNo = 101;
        students[0].marks = 85;

        students[1].rollNo = 102;
        students[1].marks = 90;

        students[2].rollNo = 103;
        students[2].marks = 78;

        for(int i=0; i<students.length; i++) {
            System.out.println("Roll No: " + students[i].rollNo + ", Marks: " + students[i].marks);
        }

    }
}
