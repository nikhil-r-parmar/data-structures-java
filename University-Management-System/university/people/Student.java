
package university.academics;

public class Student extends Person {
    private int rollNumber;

    Student(int rollNumber, String name, int age) {
        super(name, age);
        this.rollNumber = rollNumber;
    }

    public void displayDetails() {
        System.out.println("Roll No: " + rollNumber);
    }
}
