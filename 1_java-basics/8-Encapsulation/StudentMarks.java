
// Encapsulation means keeping data protected inside a class.

class Student {
    private int marks = 75;
    public void displayMarks() {
        System.out.println("Marks: " + marks);
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Student s = new Student();
        s.displayMarks();
    }
}
