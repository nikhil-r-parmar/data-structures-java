
package university.people;

public class Student extends Person {
    private String course;

    public Student(String course, String name, int id) {
        super(name, id);
        this.course = course;
    }

    public void displayDetails() {
        System.out.println("Student Course: " + course);
    }
}
