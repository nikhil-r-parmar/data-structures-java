
// Normal Interface: Can contain multiple abstract methods.

interface StudentOperations {
    void study();
    void attendLecture();
}

class Student implements StudentOperations {
    public void study() {
        System.out.println("Student is studying");
    }

    public void attendLecture() {
        System.out.println("Student is attending lecture");
    }
}

public class NormalInterface {
    public static void main(String[] args) {
        Student stu = new Student();

        stu.study();
        stu.attendLecture();
    }    
}
