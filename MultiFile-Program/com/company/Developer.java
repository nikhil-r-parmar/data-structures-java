package com.company;

public class Developer extends Employee {

    public Developer(int id) {
        super(id);
    }

    @Override
    public void displayRole() {
        System.out.println("Developer");
    }
}