
// super.methodName() calls the superclass version of a method.

class Person {
    public void display() {
        System.out.println("Person Details");
    }
}

class Employee extends Person {
    @Override
    public void display() {
        super.display();
        System.out.println("Employee Details");
    }
}

public class SuperMethod {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.display();
    }
}
