package com.company;

public class Developer extends Employee {

    int developerId;

    public Developer(int id) {
        super(id);
        developerId = id;
    }

    public void displayRole() {
        System.out.println("Developer");
    }

    public void displayId() {
        System.out.println("Developer ID: " + developerId);
    }
}