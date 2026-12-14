
// Create a Student class whose objects produce readable information when printed directly.

class Student {
    private int rollNumber;
    private String name;
    private double percentage;

    Student(int roll, String name, double per) {
        rollNumber = roll;
        this.name = name;
        percentage = per;
    }

    @Override
    public String toString() {
        return "Student{rollNumber=" + rollNumber + ", name='" + name + "', percentage=" + percentage + "}";
    }
}

public class ToString {
    public static void main(String[] args) {
        Student s = new Student(18, "Nikhil", 85.5);
        System.out.println(s);
    }
}
