
// - Static methods are hidden, not overridden.
// - Private methods cannot be overridden.
// - Constructors cannot be overridden.

class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }

    public static void showMessage() {
        System.out.println("Parent Message");
    }

    private void displayInfo() {
        System.out.println("Private Message");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child Constructor");

    }
}

public class CannotOverride {
    public static void main(String[] args) {
        Child c = new Child();
        Child.showMessage();
    }
}
