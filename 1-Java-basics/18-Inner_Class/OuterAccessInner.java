

// Outer Class Reference with Outer.this

class University {
    String name;

    University(String name) {
        this.name = name;
    }

    class Student {
        String name;

        Student(String name) {
            this.name = name;
        }

        public void displayDetails() {
            System.out.println("University: " + University.this.name);
            System.out.println("Student: " + this.name);
        }
    }
}

public class OuterAccessInner {
    public static void main(String[] args) {
        University uni = new University("KSV");
        University.Student stu = uni.new Student("Nikhil");

        stu.displayDetails();
        
    }
}
