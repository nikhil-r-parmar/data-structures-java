
// Build a small multi-package University Management System using the concepts from this training.

import university.people.Person;
import university.people.Student;
import university.people.Teacher;
import university.academics.Course;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("Nikhil", 18);
        Student s = new Student(101);        
        Teacher t = new Teacher();
    }
}
