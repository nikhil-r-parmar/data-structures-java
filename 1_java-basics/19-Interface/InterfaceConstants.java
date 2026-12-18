
// An interface can declare variables. Every interface variable is implicitly public static final, meaning it belongs to the interface and cannot be reassigned.

interface University {
    String NAME = "Kadi Sarva Vishwavidyalaya";
    int ESTABLISHED_YEAR = 2007;
}

class UniversityInfo implements University {

}

public class InterfaceConstants {
    public static void main(String[] args) {

        System.out.println("University: " + UniversityInfo.NAME);
        System.out.println("Established Year: " + UniversityInfo.ESTABLISHED_YEAR);

    }
}
