
package university.people;

public class Teacher extends Person {
    private String subject;

    public Teacher(String subject, String name, int age) {
        super(name, age);
        this.subject = subject;
    }

    public void displayDetails() {
        System.out.println("Teacher Subject: " + subject);
    }
}
