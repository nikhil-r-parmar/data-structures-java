
package com.company;

public class Employee {
    int salary;
    
    public Employee(int salary){
        this.salary = salary;
    }

    public void displaySalary() {
        System.out.println("Salary: " + salary);
    }
}
