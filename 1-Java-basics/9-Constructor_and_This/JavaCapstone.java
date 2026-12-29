
// Create an employee record system combining all four topics.

class Employee {
    static int totalEmployees = 0;
    static int companyCode;
    private int employeeId;
    private int salary;

    static {
        companyCode = 500;
        System.out.println("Company Initiallized");
    }

    Employee() {
        this(101);
    }

    Employee(int employeeId) {
        this(employeeId, 20000);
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

    public static void displayCompanyCode() {
        System.out.println("Company Code: " + companyCode);
    }

}

public class JavaCapstone {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(102);
        Employee e3 = new Employee(103, 35000);

        Employee.displayCompanyCode();
        System.out.println("Employee 1: " + e1.getEmpId() + ", " + e1.getSalary());
        System.out.println("Employee 2: " + e2.getEmpId() + ", " + e2.getSalary());
        System.out.println("Employee 3: " + e3.getEmpId() + ", " + e3.getSalary());

        System.out.println("Total Employees: " + Employee.getTotEmp());
        
    }
}