
package university.people;
import university.academics.Course;

public class Student extends Person {
    private String enrolledCourse;

    public Student(Course enrolledCourse, String name, int id) {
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
