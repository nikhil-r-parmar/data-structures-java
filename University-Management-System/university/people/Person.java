package university.people;

public class Person {
    public static final String UNIVERSITY_NAME = "KSV";
    protected String name;
    protected final int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public final void ShowId() {
        System.out.println("University ID: " + id);
    }

    public void displayDetails() {
        System.out.println(UNIVERSITY_NAME);
        System.out.println("Name: " + name);
    }
}
