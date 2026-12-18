package com.college.student;

public class Profile {
    private String name;

    public Profile(String name){
        this.name = name;
    }

    public void display() {
        System.out.println("Student: " + name);
    }
}
