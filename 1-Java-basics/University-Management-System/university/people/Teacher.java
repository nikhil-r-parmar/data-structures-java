
package university.people;

public class Teacher extends Person {
    private String department;

    public Teacher(String name, int id, String department) {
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
