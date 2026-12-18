
// Create a three-level inheritance chain and observe which overridden method executes.

class Animal {
    public void makeSound() {
        System.out.println("Animal Makes Sound...");
    }
}

class Mammal extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Mammal Sound...");
    }
}

class Dog extends Mammal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks...");
    }

    public void displayParentSound() {
        super.makeSound();
    }
}

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();

        Mammal mammal = new Dog();
        mammal.makeSound();

        Dog d = new Dog();
        d.makeSound();

        d.displayParentSound();
    }
}