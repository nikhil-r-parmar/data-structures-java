
// - super(...) calls a superclass constructor.
// - It passes values from the subclass constructor to the superclass constructor.
// - The superclass constructor executes before the subclass constructor body.
// - super(...) must be the first statement inside the subclass constructor.

class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Student extends Person {
    private int rollNo;

    Student(int rollNo) {
        super("Rahul", 19);
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}

public class Super {
    public static void main(String[] args) {
        Student s = new Student(101);

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Roll No: " + s.getRollNo());
    }
}
