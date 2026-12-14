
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

        System.out.println(s);
        System.out.println(t);

        System.out.println("Student hashCode: " + s.hashCode());
        System.out.println("Teacher hashCode: " + t.hashCode());

        System.out.println("Objects Equal: " + (s.equals(t)));

    }
}
