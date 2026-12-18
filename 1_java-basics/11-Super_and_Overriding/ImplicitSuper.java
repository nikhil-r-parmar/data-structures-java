

//If you don't write a superclass constructor call, Java automatically inserts super() as the first constructor statement.
// - This calls the superclass's no-argument constructor.
// - If the superclass has no matching no-argument constructor, compilation fails.
// - The superclass constructor executes before the subclass constructor body.

class Device {
    Device() {
        System.out.println("Device Constructor");
    }

}

class Laptop extends Device {
    Laptop() {
        System.out.println("Laptop Constructor");
    }
}

public class ImplicitSuper {
    public static void main(String[] args) {
        new Laptop();
    }
}
