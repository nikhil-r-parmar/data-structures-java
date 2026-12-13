import com.company.Employee;
import com.company.Developer;
import com.company.Manager;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Developer(101);
        emp.displayRole();
        emp.displayId();
        emp.displayDevId();

        emp = new Manager(102);
        emp.displayRole();
        emp.displayId();
        emp.displayManId();

    }
}