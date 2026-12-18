
// Create a Java program demonstrating the different uses of final variables.

class Student {
    final int rollNumber;
    final static String COLLEGE_NAME = "KSV";
    final String registrationCode;

    Student(int rollNumber, String registrationCode) {
        this.rollNumber = rollNumber;
        this.registrationCode = registrationCode;
    }

    public final void displayDetails() {
        final int local = 500;

        System.out.println("College: " + COLLEGE_NAME);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Registration Code: " + registrationCode);
        System.out.println("Local Value: " + local);

    }
}

public class FinalVar {
    public static void main(String[] args) {
        Student s1 = new Student(101, "REG101");
        Student s2 = new Student(102, "REG102");

        s1.displayDetails();
        s2.displayDetails();

    }
}
