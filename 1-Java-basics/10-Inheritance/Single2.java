
// Single inheritance means one subclass directly extends one superclass.


class Employee {
    private int employeeId;
    private int salary;

    public void setDetails(int employeeId, int salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public int getEmpId() {
        return employeeId;
    }

    public int getSalary() {
        return salary;
    }
}

class Manager extends Employee {
    private String department;

    public void setDept(String department) {
        this.department = department;
    }

    public String getDept() {
        return department;
    }
}

public class Single2 {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.setDetails(501, 45000);
        m.setDept("IT");

        System.out.println("Employee ID: " + m.getEmpId());
        System.out.println("Salary: " + m.getSalary());
        System.out.println("Department: " + m.getDept());
        
    }
}
