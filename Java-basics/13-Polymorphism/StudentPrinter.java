
public class StudentPrinter {

    public static void display(String name, int rollNo) {
        System.out.println("Name: " + name + ", Roll No: " + rollNo);
    }

    public static void display(int rollNo, String name) {
        System.out.println("Name: " + name + ", Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        display(18, "Nikhil");
        display("Nikhil", 18);
    }
}
