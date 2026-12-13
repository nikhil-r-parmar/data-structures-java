package com.company;

public class Manager extends Employee {

    int managerId;

    public Manager(int id) {
        super(id);
    }

    public void displayRole() {
        System.out.println("Manager");
    }

    public void displayId() {
        System.out.println("Manager ID: " + managerId);
    }
}