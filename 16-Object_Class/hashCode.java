
// Understanding hashCode()

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }
}

public class hashCode {
    public static void main(String[] args) {
        Student first = new Student(18, "Nikhil");
        Student second = new Student(77, "Khushi");

        System.out.println("Students equal: " + (first.equals(second)));
        System.out.println("First hashCode: " + first.hashCode());
        System.out.println("Second hashCode: " + second.hashCode());
        System.out.println("hash codes equal: " + ((first.hashCode).equals(second.hashCode())));

    }
}
