
// A company manages employees. There are two types of employees: Developer and Manager.

class Employee {
    private String name;
    private int employeeId;

    Employee(String name, int employeeId){
        this.name = name;
        this.employeeId = employeeId;
    }

    public void displayDetails() {
        System.out.println("\nName: " + name);
        System.out.println("Employee Id: " + employeeId);

    }

    public int calculateSalary() {
        return 20000;
    }
}


class Developer extends Employee {
    private String programmingLanguage;

    Developer(String programmingLanguage) {
        super("Rahul", 101);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public int calculateSalary() {
        return 35000;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Manager extends Employee {
    private String department;

    Manager(String department) {
        super("Amit", 102);
        this.department = department;
    }

    @Override
    public int calculateSalary() {
        return 50000;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
    }
}


public class InheritanceHierarchy {
    public static void main(String[] args) {
        Developer dev = new Developer("Java");
        dev.displayDetails();
        System.out.println("Salary: " + dev.calculateSalary());

        Manager man = new Manager("IT");
        man.displayDetails();
        System.out.println("Salary: " + man.calculateSalary());

    }
}
