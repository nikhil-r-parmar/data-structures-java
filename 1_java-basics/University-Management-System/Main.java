
// Build a small multi-package University Management System using the concepts from this training.

import university.people.Person;
import university.people.Student;
import university.people.Teacher;
import university.academics.Course;

public class Main {
    public static void main(String[] args) {
        Course cs101 = new Course(101, "Data Structures");

        Student student = new Student("Aarav", 102, cs101);
        Teacher teacher = new Teacher("Nikita Desai", 101, "Computer Science");

        // Subclasses directly inherit and execute Person's final showId() method
        student.ShowId();
        teacher.ShowId();

        // Dynamic Method Dispatch using a Person[] reference array
        Person[] people = {
            new Person("Nikhil", 18),
            student,
            teacher
        };

        for(Person p : people) {
            p.ShowId();
            p.displayDetails();
        }
        
    }
}
