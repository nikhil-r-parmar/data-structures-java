
package university.people;
import university.academics.Course;

public class Student extends Person {
    private Course enrolledCourse;

    public Student(String name, int id, Course enrolledCourse) {
        super(name, id);
        this.enrolledCourse = enrolledCourse;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Student");
        enrolledCourse.displayCourse();
    }
}
