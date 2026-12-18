
// You can use this to call another instance method belonging to the same object.
// This makes it clear that the method being called belongs to the current object.

class Student {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public void displayMarks() {
        System.out.println("Marks:  " + marks);
    }

    public void showResult() {
        this.displayMarks();
    }

}

public class ThisKeyword2 {
    public static void main(String[] args) {
        Student s1 = new Student(85);
        Student s2 = new Student(45);

        s1.showResult();
        s2.showResult();

    }
}
