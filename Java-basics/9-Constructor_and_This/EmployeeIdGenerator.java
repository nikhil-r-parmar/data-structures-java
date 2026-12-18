
// Combined Static, Constructors and Encapsulation

class Employee {
    static int totalEmployees = 0;
    private int employeeId;
    private int salary;

    Employee() {
        this(101, 2000);
    }

    Employee(int employeeId, int salary) {
        this.employeeId = employeeId;
        this.salary = salary;
        totalEmployees++;
    }

    public int getEmpId() {
        return employeeId;
    }

    public int getSalary() {
        return salary;
    }

    public static int getTotEmp() {
        return totalEmployees;
    }
}

public class EmployeeIdGenerator {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(102, 30000);
        Employee e3 = new Employee(103, 40000);

        System.out.println("Employee ID: " + e1.getEmpId());
        System.out.println("Salary: " + e1.getSalary());

        System.out.println("Employee ID: " + e2.getEmpId());
        System.out.println("Salary: " + e2.getSalary());

        System.out.println("Employee ID: " + e3.getEmpId());
        System.out.println("Salary: " + e3.getSalary());

        System.out.println("Total Employees:" + Employee.getTotEmp());

    }
}
