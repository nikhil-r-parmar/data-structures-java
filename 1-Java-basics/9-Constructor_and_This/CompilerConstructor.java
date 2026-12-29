
// Java provides a default constructor automatically when you don't write any constructor in a class.

// It initializes instance variables with their default values.
// For int, the default value is 0.
// Once you write any constructor yourself, Java stops providing the compiler-generated default constructor.

class Employee {
    int employeeId;
    int salary;

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

public class CompilerConstructor {
    public static void main(String[] args) {
        Employee e = new Employee();
        Employee e2 = new Employee();

        e.displayDetails();
        e2.displayDetails();

        e.employeeId = 101;
        e.salary = 25000;

        e.displayDetails();

    }    
}
