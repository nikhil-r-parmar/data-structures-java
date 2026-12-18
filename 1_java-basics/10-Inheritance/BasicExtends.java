
// Inheritance allows one class to acquire members from another class.

class Person {
    private String name;
    private int age;

    public void setDetails(String name, int age) {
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

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}

public class BasicExtends {
    public static void main(String[] args) {
        Student s = new Student();
        s.setDetails("Rahul", 19);
        s.setRollNo(101);
        
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Roll No: " + s.getRollNo());

   } 
}
