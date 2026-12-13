package com.company;

public class Manager extends Employee {

    public Manager(int id) {
        super(id);
    }

    public void displayRole() {
        System.out.println("Manager");
    }
}