// Create two classes inside the same package and test default access from another package.

import com.company.*;

public class Main {
    public static void main(String[] args) {

        // this all not allowed because default only accessible in same package.
        com.company.Employee emp = new com.company.Employee(25000);
        emp.displaySalary();
    }
}
