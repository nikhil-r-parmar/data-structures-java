package com.college.teacher;

public class Profile {
    private String name;

    public Profile(String name){
        this.name = name;
    }

    public void display() {
        System.out.println("Teacher: " + name);
    }
}
