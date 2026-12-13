
// Create a superclass Animal and two subclasses Dog and Cat.
// understand dynamic method dispatch and runtime polymorphism

class Animal {
    public void makeSound() {
        System.out.println("Animal Makes Sound...");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks...");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows...");
    }
}

public class RunTime {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();

        Animal animal2 = new Cat();
        animal2.makeSound();
    }
}
