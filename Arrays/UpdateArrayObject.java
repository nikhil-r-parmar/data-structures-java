
// A school wants to increase the marks of a particular student using an instance method.

class Student {
    int rollNo;
    int marks;

    public void addBonus() {
        marks += 10;
    }
}

public class UpdateArrayObject {
    public static void main(String[] args){
        Student[] students = new Student[3];
        students[0] = new Student();
        students[1] = new Student();
        students[2] = new Student();

        students[0].rollNo = 101;
        students[0].marks = 70;

        students[1].rollNo = 102;
        students[1].marks = 80;

        students[2].rollNo = 103;
        students[2].marks = 90;

        for(Student student : students) {
            if (student.rollNo == 102) {
                student.addBonus();
            }
        }

        for(Student student : students) {
            System.out.println("Roll No: " + (student.rollNo) + ", Marks: " + student.marks);
        }
 
    }
}
