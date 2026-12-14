
// == vs equals() with Objects

class Student {
    int rollNumber;
    String name;

    Student(int roll, String name) {
        rollNumber = roll;
        this.name = name;
    }
}

public class equals {
    public static void main(String[] args) {
        Student first = new Student(18, "Nikhil");
        Student second = new Student(18, "Nikhil");
        Student third = first;
        
        System.out.println("first == second: " + (first == second));
        System.out.println("first.equals(second): " + (first.equals(second)));

        System.out.println("first == third: " + (first == third));
        System.out.println("first.equals(third): " + (first.equals(third)));

        System.out.println("first hashcode: " + first.hashCode());
        System.out.println("first hashcode: " + second.hashCode());
        System.out.println("first hashcode: " + third.hashCode());

    }
}
