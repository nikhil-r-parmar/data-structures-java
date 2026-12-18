
// An anonymous object is created using new without storing it in a reference variable.

/*
- An anonymous object is created using new without storing it in a reference variable.
- You can immediately call a method on that object.
- It is useful when an object is needed only once.
- Every new expression creates a separate object.
- You cannot reuse an anonymous object through a reference variable.
- Common confusion: an anonymous object is still a normal object; only its reference is not stored in a variable.
*/

class Calculator {
    public int square(int number) {
        return number * number;
    }

    public int cube(int number) {
        return number * number * number;
    }

}

public class AnonymousObject {
    public static void main(String[] args) {
        System.out.println("Square: " + new Calculator().square(5));
        System.out.println("Cube: " + new Calculator().cube(3));

    }
}
