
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

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks...");
    }
}

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        
    }
}