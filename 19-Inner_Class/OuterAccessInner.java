

// Outer Class Reference with Outer.this

class University {
    String name;

    University(String name) {
        this.name = name;
    }

    class Student {
        String name;

        Student(String name) {
            this.name = name;
        }
    }
}

public class OuterAccessInner {
    public static void main(String[] args) {
        
    }
}
