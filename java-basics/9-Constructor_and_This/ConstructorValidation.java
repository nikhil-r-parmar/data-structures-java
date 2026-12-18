
// Now combine constructors with encapsulation and static initialization.

class Employee {
    static int totalEmployees = 0;
    private int employeeId;
    private int salary;

    Employee(int id, int sal) {
        employeeId = id;

        if (sal>=0) {
            salary = sal;
        } else {
            System.out.println("Invalid Salary");
        }

        totalEmployees++;
    }

    public int getEmpId() {
        return employeeId;
    }

    public int getSalary() {
        return salary;
    }

    public static int getTotalEmp() {
        return totalEmployees;
    }

}

public class ConstructorValidation {
    public static void main(String[] args) {
        Employee emp1 = new Employee(101, 2500);
        Employee emp2 = new Employee(102, -500);

        System.out.println("Employee ID: " + emp1.getEmpId());
        System.out.println("Salary: " + emp1.getSalary());
        System.out.println("Employee ID: " + emp2.getEmpId());
        System.out.println("Salary: " + emp2.getSalary());

        System.out.println("\nTotal Employees: " + Employee.getTotalEmp());

    }
}
