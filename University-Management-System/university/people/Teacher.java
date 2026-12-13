
package university.people;

public class Teacher extends Person {
    private String department;

    public Teacher(String department, String name, int id) {
        super(name, id);
        this.department = department;
    }

    public void displayDetails() {
        System.out.println("Teacher Department: " + department);
    }
}
