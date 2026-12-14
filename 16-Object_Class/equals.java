
// == vs equals() with Objects

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }
}

public class equals {
    public static void main(String[] args) {
        Student first = new Student(18, "Nikhil");
        Student second = new Student(18, "Nikhil");
        Student third = new Student(first.rollNumber, first.name);

    }
}
