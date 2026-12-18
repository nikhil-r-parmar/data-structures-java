
// A school wants to initialize its shared school code using a static block.

class School {
    static int schoolCode;

    //The static block runs before main() because School is the class containing main. It runs only once.

    // - Static block in the class containing main → runs before main.
    // - Static block in another class → runs when that class is first actively used.

    static {
        System.out.println("Static Block Executed");
        schoolCode = 1500;
    }
}

public class InitializeStatic {
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        System.out.println("School Code: " + School.schoolCode);
        
        School s1 = new School();
        School s2 = new School();

        System.out.println("School Code: " + School.schoolCode);

    }
}
