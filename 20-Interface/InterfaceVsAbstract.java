
// An interface is useful when different classes need to follow the same contract.

// An abstract class is useful when related classes share common state or implementation.

interface Payable {
    void calculatePayment();
}

class Employee implements Payable {
    @Override
    public void calculatePayment() {
        System.out.println("Employee payment calculated");
    }
}

class Freelancer implements Payable {
    @Override
    public void calculatePayment() {
        System.out.println("Freelancer payment calculated");
    }
}

public class InterfaceVsAbstract {
    public static void main(String[] args) {
        Employee emp = new Employee();
        Freelancer freelance = new Freelancer();

        emp.calculatePayment();
        freelance.calculatePayment();
    }
}
