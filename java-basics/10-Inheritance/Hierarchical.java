
// Hierarchical inheritance means multiple subclasses extend the same superclass.

class Person {
    private String name;
    private int age;

    public void setPerson(String name, int age) {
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

class Teacher extends Person {
    private String subject;

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }
}

class Student extends Person {
    private int rollNo;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRolNo() {
        return rollNo;
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        Student s = new Student();

        t.setPerson("Amit", 35);
        t.setSubject("Java");

        s.setPerson("Rahul", 19);
        s.setRollNo(101);

        System.out.println("Teacher Name: " + t.getName());
        System.out.println("Teacher age: " + t.getAge());
        System.out.println("Subject: " + t.getSubject());

        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Age: " + s.getAge());
        System.out.println("Roll No: " + s.getRolNo());

    }
}