
// Java allows one constructor to call another constructor in the same class using this().

// this() calls another constructor of the same class.
// It must be the first statement inside the constructor.
// It helps avoid repeating initialization code.

class Employee {
    int employeeId;
    int salary;

    Employee() {
        this(101, 25000);
    }

    Employee(int employeeId, int salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }

}

public class ConstructorChain {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(102, 35000);

        e1.displayDetails();
        e2.displayDetails();
        
    }
}
