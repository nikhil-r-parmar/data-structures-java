
// Overriding equals() with Downcasting

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj;
    }

}

public class OverridingEquals {
    public static void main(String[] args) {
        Student s1 = new Student(18, "Nikhil");
        Student s2 = new Student(18, "Nikhil");

        Student s3 = new Student(19, "Aarav");

        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
        System.out.println(s1.equals(null));

    }
}
