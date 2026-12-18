
// Normal Interface: Can contain multiple abstract methods.

interface StudentOperations {
    void study();
    void attendLacture();
}

class Student implements StudentOperations {
    public void study() {
        System.out.println("Student is studying");
    }

    public void attendLacture() {
        System.out.println("Student is attending lacture");
    }
}

public class NormalInterface {
    public static void main(String[] args) {
        
    }    
}
