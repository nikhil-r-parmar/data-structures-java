
// A parameterized constructor accepts values when an object is created.
// This allows different objects to start with different values.

class Employee {
    int employeeId;
    int salary;

    Employee(int empid, int sal) {
        employeeId = empid;
        salary = sal;
    }

    public void displaySalary() {
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

public class ParameterizedConstructor {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, 25000);
        Employee e2 = new Employee(102, 35000);

        e1.displaySalary();
        e2.displaySalary();
        
    }
}
