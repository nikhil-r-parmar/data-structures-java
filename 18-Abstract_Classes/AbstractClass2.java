
// create abstarct class to display employees details;

abstract class Employee {
    String name;
    int employeeId;

    Employee(String name, int empID) {
        this.name = name;
        employeeId = empID;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Id: " + employeeId);
    }

}


class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int empId, double salary) {
        super(name, empId);
        monthlySalary = salary;
    }

    public double calculateSalary() {
        return monthlySalary;
    }
}


public class AbstractClass2 {
    public static void main(String[] args) {
        
    }
}
