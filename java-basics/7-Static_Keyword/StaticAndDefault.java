
// A company maintains a shared company code and individual employee salaries.

class Employee {
    static int companyCode;
    int salary;
}

public class StaticAndDefault {
    public static void main(String[] args) {

        System.out.println("Default Company Code: " + Employee.companyCode);

        Employee emp1 = new Employee();
        Employee emp2 = new Employee();

        System.out.println("\nDefault Salaries: ");
        System.out.println("Employee 1: " + emp1.salary);
        System.out.println("Employee 2: " + emp2.salary);

        Employee.companyCode = 700;
        emp1.salary = 25000;
        emp2.salary = 30000;

        System.out.println("\nAfter Assigning Values:");
        System.out.println("Company Code: " + Employee.companyCode);
        System.out.println("Employee 1: " + emp1.salary);
        System.out.println("Employee 2: " + emp2.salary);

    }
}
