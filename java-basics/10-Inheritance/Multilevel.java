
// - Multilevel inheritance creates a chain of inheritance.
// - Class B extends Class A
// - Class C extends Class B.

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
    private String duty;

    public void setDuty(String duty) {
        this.duty = duty;
    }

    public String getDuty() {
        return duty;
    }
}

public class Multilevel {
    public static void main(String[] args) {

        Monitor m = new Monitor();
        m.setName("Rahul");
        m.setRollNo(101);
        m.setDuty("Class Monitor");

        System.out.println("Name: " + m.getName());
        System.out.println("Roll No: " + m.getRollNo());
        System.out.println("Duty: " + m.getDuty());
        
    }
}
