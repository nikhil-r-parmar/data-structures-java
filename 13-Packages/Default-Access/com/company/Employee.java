
package com.company;

public class Employee {
    int salary;
    
    Employee(int salary){
        this.salary = salary;
    }

    void displaySalary() {
        System.out.println("Salary: " + salary);
    }
}
