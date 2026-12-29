
// Anonymous Objects: Passing as an Argument

class Student {
    private String name;
    private int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

}

class StudentPrinter {

    String name;
    int marks;

    StudentPrinter(Student student) {
        this.name = student.getName();
        this.marks = student.getMarks();
    }

    public void displayStudent() {
        System.out.println("\nStudent Name: " + name);
        System.out.println("Student Marks: " + marks);
    }
}

public class AnonymousObject2 {
    public static void main(String[] args) {
        new StudentPrinter(new Student("Rahul", 85)).displayStudent();
    }
}
