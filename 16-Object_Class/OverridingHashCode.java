
// Overriding hashCode() Consistently with equals()

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) {
            return true;

        } else if (obj instanceof Student) {
            Student s = (Student) obj;
            return (s.rollNumber == this.rollNumber && (s.name).equals(this.name));
        }

        return false;
    }

    @Override
    public int hashCode() {
        return 31 * rollNumber + name.hashCode();
    }

}

public class OverridingHashCode {
    public static void main(String[] args) {
        
    }
}
