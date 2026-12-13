
package university.academics;
import people.Student;

public class Teacher extends Person {
    private String subject;

    Teacher(String subject, String name, int age) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("Teacher Subject: " + subject);
    }
}
