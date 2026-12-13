package com.company;

public class Employee {
    final int id;

    public Employee(int id) {
        this.id = id;
    }

    public final void displayId() {
        System.out.println("Employee ID: " + id);
    }

    public void displayRole() {
        System.out.println("Employee");
    }

    public static final String COMPANY = "TechCorp";
}