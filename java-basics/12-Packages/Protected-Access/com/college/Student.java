
package com.college;
import com.people.Person;

public class Student extends Person {
    public Student(int age) {
        super(age);
    }

    public void showStudentAge() {
        System.out.println("Student Age: " + age);
    }
}
