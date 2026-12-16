
// - A member inner class is declared inside another class, outside its methods.
// - It is a non-static class.
// - It can directly access private members of its outer class.
// - Each inner-class object is associated with an outer-class object.
// - You can create an inner object from outside using an outer object.

// Create a College class containing a member inner class named Student.


class College {
    String collegeName;

    College(String name) {
        collegeName = name;
    }

    class Student {
        private String studentName;

        Student(String sname) {
            studentName = sname;
        }

        public void displayDetails() {
            System.out.println("College Name: " + collegeName);
            System.out.println("Student Name: " + studentName);
        }
    }
}


public class MemberInnerClass {
    public static void main(String[] args) {
        College clg = new College("KSV");

        College.Student s = new College.Student("Nikhil");

        s.displayDetails();
        
    }
}
