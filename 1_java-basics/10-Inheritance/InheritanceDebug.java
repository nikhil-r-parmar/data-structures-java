
// Identify and fix the errors without changing the intended behaviour.

class Person {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    private int rollNo;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}

class Monitor extends Student {
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Roll No: " + getRollNo());
    }
}

public class InheritanceDebug {
    public static void main(String[] args) {
        Monitor monitor = new Monitor();
        monitor.setName("Rahul");
        monitor.setRollNo(18);
        monitor.display();
    }
}