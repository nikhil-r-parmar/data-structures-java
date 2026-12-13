
// Create a Java program demonstrating the different uses of final variables.

class Student {
    final int rollNumber;
    final static String COLLEGE_NAME = "KSV";
    final int registrationCode;

    Student(int rollNumber, int registrationCode) {
        this.rollNumber = rollNumber;
        this.registrationCode = registrationCode;
    }

    public final void displayDetails() {
        System.out.println("College: " + COLLEGE_NAME);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Registration Code: " + registrationCode);

    }
}

public class FinalVar {
    public static void main(String[] args) {
        
    }
}
