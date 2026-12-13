
package university.people;

public class Teacher extends Person {
    private String department;

    public Teacher(String department, String name, int id) {
        super(name, id);
        this.department = department;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Teacher");
        System.out.println("Department: " + department);
    }
}
