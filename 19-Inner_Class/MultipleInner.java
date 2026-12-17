

// Create a Department class containing a member inner class named Employee.


class Department {
    private String departmentName;

    Department(String name) {
        departmentName = name;
    }

    class Employee {
        String employeeName;

        Employee(String empName) {
            employeeName = empName;
        }

        public void displayDetails() {
            System.out.println("\nDepartment: " + departmentName);
            System.out.println("Employee Name: " + employeeName);
        }
    }
}



public class MultipleInner {
    public static void main(String[] args) {
        Department dept = new Department("Computer Science");
        Department dept2 = new Department("Information Technology");

        Department.Employee emp1 = dept.new Employee("Nikhil");
        Department.Employee emp2 = dept.new Employee("Aarav");

        Department.Employee emp3 = dept2.new Employee("Priya");

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();

    }
}
