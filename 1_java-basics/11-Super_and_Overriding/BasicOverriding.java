
// - Method overriding happens when a subclass provides its own version of an inherited method.
// - The method must have the same name and parameter list.
// - The return type must be the same for this topic.
// - The subclass method replaces the inherited method's implementation when called on that subclass object.
// - Use @Override to mark the method as an override.

class Animal {
    public void makeSound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog Barks");
    }
}

public class BasicOverriding {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.makeSound();
    }
}
