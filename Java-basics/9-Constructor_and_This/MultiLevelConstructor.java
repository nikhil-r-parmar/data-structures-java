
// Now practise chaining across three constructors.

class Student {
    int rollNo;
    int marks;

    Student() {
        this(101);
    }

    Student(int rollNo) {
        this(rollNo, 80);
    }

    Student(int rollNo, int marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("Roll No.: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class MultiLevelConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102);
        Student s3 = new Student(103, 95);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

    }
}
