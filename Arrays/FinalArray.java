
// A school maintains student records using an array of objects. The array has a fixed capacity of 5, but currently only 3 student records are used.

class Student {
    int rollNo;
    int marks;
}

public class FinalArray {
    public static void main(String[] args) {
        Student[] students = new Student[5];

        for(int i=0; i<3; i++) {
            students[i] = new Student();
        }

        students[0].rollNo = 101;
        students[0].marks = 70;

        students[1].rollNo = 102;
        students[1].marks = 80;

        students[2].rollNo = 103;
        students[2].marks = 90;

        int count = 3;

        System.out.println("Array Capacity: " + students.length);
        System.out.println("Used Elements: " + count);


        for(Student s : students) {
            if(s != null) {
                s.marks += 5;
            }
        }

        System.out.println("\nAfter Bonus: ");
        for(int i=0; i<count; i++) {
            System.out.println(students[i].rollNo + " " + students[i].marks);
        }


        students[count] = new Student();
        count++;
        System.out.println(students[count-1].marks);
        for(int i=count-1; i>2; i--) {
            students[i] = students[i-1];
            // System.out.println(students[i-1].rollNo);
        }
        students[1].rollNo = 104;
        students[1].marks = 85;

        System.out.println("\nAfter Bonus: ");
        for(int i=0; i<count; i++) {
            System.out.println(students[i].rollNo + " " + students[i].marks);
        }


    }
}
