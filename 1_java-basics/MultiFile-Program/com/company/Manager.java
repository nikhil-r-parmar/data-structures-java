package com.company;

public class Manager extends Employee {

    public Manager(int id) {
        super(id);
    }

    @Override
    public void displayRole() {
        System.out.println("Manager");
    }

}