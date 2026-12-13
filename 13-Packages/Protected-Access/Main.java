
// Create a superclass and subclass in different packages to understand protected access.

import com.college.*;

public class Main {
    public static void main(String[] args) {
        com.college.Student s = new com.college.Student(20);
        s.showStudentAge();
        s.displayAge();
    }
}
