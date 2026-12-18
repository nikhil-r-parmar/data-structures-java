
// Build a University Management System using all five topics from this training.


// person class that handles details about person.
class Person {
    private String name;
    private int age;
    static int totalPeople = 0;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        totalPeople++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayDetails() {
        System.out.println("\nName: " + name);
        System.out.println("Age: " + age);
    }

}


// student class that handles person's student related details.
class Student extends Person {
    private int rollNo;
    private int marks;

    Student(int rollNo, int marks, String name, int age) {
        super(name, age);
        this.rollNo = rollNo;
        this.marks = marks;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Roll No: " + rollNo);
    }

    public String calculateResult(int marks) {
        if(marks >= 33) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public int calculateResult(int marks1, int marks2){
        return marks1 + marks2;
    }

}


// monitor class that handles student's details about monitor responsibility
class Monitor extends Student {
    private String responsibility;

    Monitor(String responsibility, int rollNo, int marks, String name, int age) {
        super(rollNo, marks, name, age);
        this.responsibility = responsibility;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Responsibility: " + responsibility);
    }
}


// class that handles details about teacher subjects.
class Teacher extends Person {
    private String subject;

    Teacher(String subject, String name, int age) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Subject: " + subject);
    }
}

class Anonymous {
    public void AnonymousMethod() {
        System.out.println("Anonymous Object Created...");
    }
}


public class UniversityManagementSystem {
    public static void main(String[] args) {

        new Anonymous().AnonymousMethod();

        Student student = new Student(101, 75, "Rahul", 19);
        student.displayDetails();
        System.out.println("Result: " + student.calculateResult(75));
        System.out.println("Total Marks: " + student.calculateResult(75, 85));

        Monitor monitor = new Monitor("Class Monitor", 102, 85, "Amit", 20);
        monitor.displayDetails();

        Teacher teacher = new Teacher("Java", "Neha", 30);
        teacher.displayDetails();

        System.out.println("Total People: " + Person.totalPeople);

        
    }
}
