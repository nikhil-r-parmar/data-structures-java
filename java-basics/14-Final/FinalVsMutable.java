
// Create a Java program demonstrating the difference between a final reference and the object it refers to.

class Student {
    String name;
}

public class FinalVsMutable {
    public static void main(String[] args) {
        final Student s = new Student();
        s.name = "Nikhil";
        System.out.println("Student Name: " + s.name);

        final int[] arr = {10, 20, 30};
        arr[1] = 200;

        for(int no : arr) {
            System.out.println(no);
        }

        // final restricts reassignment of the reference. it dose not make the referenced object or array immutable.
    }
}
