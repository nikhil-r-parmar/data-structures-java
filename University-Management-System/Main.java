
// Build a small multi-package University Management System using the concepts from this training.

import university.people.Person;
import university.people.Student;
import university.people.Teacher;
import university.academics.Course;

public class Main {
    public static void main(String[] args) {
        Course cs101 = new Course(101, "Data Structures");

        Person[] people = new Person[3];
        people[0] = new Person("Nikhil", 18);
        people[1] = new Student("Aarav", 102, cs101);
        people[2] = new Teacher("Nikita Desai", 101, "Computer Science");

        for(Person p : people) {
            p.displayDetails();
        }
        
    }
}
