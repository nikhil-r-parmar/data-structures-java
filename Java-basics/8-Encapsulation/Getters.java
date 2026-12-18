
// A getter is a public method that returns the value of a private field

class Student {
    private int marks = 85;

    public int getMarks() {
        return marks;
    }
}

public class Getters {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println("Student Marks: " + s.getMarks());

    }
}
