package com.company;

public class Developer extends Employee {

    public Developer(int id) {
        super(id);
    }

    public void displayRole() {
        System.out.println("Developer");
    }

    public void displayId() {
        System.out.println("Developer ID");
    }
}