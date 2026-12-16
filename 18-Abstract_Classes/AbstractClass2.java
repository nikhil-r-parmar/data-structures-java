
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


class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int empId, double hourRate, int hourWorked) {
        super(name, empId);
        hourlyRate = hourRate;
        hoursWorked = hourWorked;
    }

    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}


public class AbstractClass2 {
    public static void main(String[] args) {
        FullTimeEmployee ftEmp = new FullTimeEmployee("Nikhil", 101, 30000);
        PartTimeEmployee ptEmp = new PartTimeEmployee("Aarav", 102, 200, 40);

        ftEmp.displayDetails();
        System.out.println("Salary: " + ftEmp.calculateSalary());

        ptEmp.displayDetails();
        System.out.println("Salary: " + ptEmp.calculateSalary());
        
    }
}
