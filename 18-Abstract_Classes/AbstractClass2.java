
// create abstarct class to display employees details;

abstract class Employee {
    String name;
    int employeeId;

    Employee(String name, int empID) {
        this.name = name;
        employeeId = empID;
    }

    public abstract int calculateSalary();

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Id: " + employeeId);
    }

}

public class AbstractClass2 {
    public static void main(String[] args) {
        
    }
}
