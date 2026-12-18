import com.company.Employee;
import com.company.Developer;
import com.company.Manager;

public class Main {
    public static void main(String[] args) {

        System.out.println("Company Name: " + Employee.COMPANY);

        Employee emp = new Developer(101);
        emp.displayRole();
        emp.displayId();

        emp = new Manager(102);
        emp.displayRole();
        emp.displayId();

    }
}