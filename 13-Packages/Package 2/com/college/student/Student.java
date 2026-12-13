
package com.college.student;

public class Student {
    private String name;
    private int rollNumber;

    public Student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
    }

    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll No: " + rollNumber);
    }
}
