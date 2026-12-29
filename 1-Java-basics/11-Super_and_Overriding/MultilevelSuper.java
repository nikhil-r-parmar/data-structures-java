

// Every class in a multilevel chain can have a parameterized constructor.

class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    private int rollNo;

    Student(int rollNo) {
        super("Nikhil");
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}

class Monitor extends Student {
    private String duty;

    Monitor(String duty) {
        super(18);
        this.duty = duty;
    }

    public String getDuty() {
        return duty;
    }
}

public class MultilevelSuper {
    public static void main(String[] args) {
        Monitor monitor = new Monitor("Class Monitor");

        System.out.println("Name: " + monitor.getName());
        System.out.println("Roll No: " + monitor.getRollNo());
        System.out.println("Duty: " + monitor.getDuty());

    }
}
