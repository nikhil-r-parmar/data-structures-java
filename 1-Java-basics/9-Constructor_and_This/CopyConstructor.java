
//A copy constructor is a programmer-written constructor that accepts an object of the same class.
// It copies the field values from the existing object into a new object.
// Java does not provide a built-in copy constructor.

class Employee {
    int employeeId;
    int salary;

    Employee(int id, int amount) {
        employeeId = id;
        salary = amount;
    }

    Employee(Employee emp) {
        employeeId = emp.employeeId;
        salary = emp.salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }

}

public class CopyConstructor {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, 25000);
        Employee e2 = new Employee(e1);

        e1.displayDetails();
        e2.displayDetails();

        e2.salary = 35000;
        System.out.println("\nAfter Updating Copy: ");
        e1.displayDetails();
        e2.displayDetails();

    }
}
