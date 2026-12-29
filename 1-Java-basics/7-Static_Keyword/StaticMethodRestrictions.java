
//A student record stores individual marks and provides a static method to display a fixed school message.

class Student {
    static int schoolCode = 500;
    int marks;

    static void displaySchoolCode() {
        // static method directly access school code but not marks because marks is not declared as static and it requires class object to access it.

        System.out.println("School Code: " + schoolCode);
    }
}

public class StaticMethodRestrictions {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.marks = 75;
        s2.marks = 90;

        Student.displaySchoolCode();
        System.out.println("Student 1 Marks: " + s1.marks);
        System.out.println("Student 2 Marks: " + s2.marks);

    }
}
