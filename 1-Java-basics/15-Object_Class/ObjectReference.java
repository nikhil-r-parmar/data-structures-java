
// Object as a Universal Reference

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}

class Teacher {
    String subject;

    Teacher(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Teacher{subject='" + subject + "'}";
    }
}

public class ObjectReference {
    public static void main(String[] args) {
        Student s = new Student("Nikhil");
        Teacher t = new Teacher("Kashmira Madam");

        Object obj1 = s;
        Object obj2 = t;

        System.out.println(obj1);
        System.out.println(obj2);

        System.out.println("Student hashCode: " + obj1.hashCode());
        System.out.println("Teacher hashCode: " + obj2.hashCode());

        System.out.println("Objects Equal: " + (obj1.equals(obj2)));

    }
}
