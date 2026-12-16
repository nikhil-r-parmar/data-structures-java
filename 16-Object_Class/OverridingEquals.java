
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
        
    }
}
