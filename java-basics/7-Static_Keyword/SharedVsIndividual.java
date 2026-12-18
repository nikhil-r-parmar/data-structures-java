
// A school has several student objects. Every student belongs to the same school, but each student has their own marks.

class Student {
    static int schoolCode = 500;
    int marks;
}

public class SharedVsIndividual {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.marks = 70;
        s2.marks = 80;
        s3.marks = 90;

        System.out.println("Before Changing School Code:");
        System.out.println("Student 1: School Code = " + s1.schoolCode + ", Marks = " + s1.marks);
        System.out.println("Student 2: School Code = " + s2.schoolCode + ", Marks = " + s2.marks);
        System.out.println("Student 3: School Code = " + s3.schoolCode + ", Marks = " + s3.marks);

        Student.schoolCode = 900;
        // Changing the shared variable affects all three students. Their individual marks remain unchanged.
        System.out.println("\nAfter Changing School Code:");
        System.out.println("Student 1: School Code = " + s1.schoolCode + ", Marks = " + s1.marks);
        System.out.println("Student 2: School Code = " + s2.schoolCode + ", Marks = " + s2.marks);
        System.out.println("Student 3: School Code = " + s3.schoolCode + ", Marks = " + s3.marks);

    }
}
