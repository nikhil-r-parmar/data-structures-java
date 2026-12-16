
// Overriding equals() with Downcasting

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Student obj) {
        return (obj.rollNumber == rollNumber && this.name == obj.name);
    }

}

public class OverridingEquals {
    public static void main(String[] args) {
        Student s1 = new Student(18, "Nikhil");
        Student s2 = new Student(18, "Nikhil");

        Student s3 = new Student(19, "Aarav");

    }
}
