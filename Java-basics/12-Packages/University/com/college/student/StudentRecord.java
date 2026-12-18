
package com.college.student;

public class StudentRecord {
    private String name;
    private int rollNo;

    public StudentRecord(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}
