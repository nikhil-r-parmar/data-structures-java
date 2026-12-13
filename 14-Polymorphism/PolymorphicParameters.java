
// Create a method that accepts an Animal reference and works with different animal objects.

class AnimalHandler {
    public void makeAnimalSound(Animal animal) {
        animal.makeSound();
    }
}

public class PolymorphicParameters {
    public static void main(String[] args) {
        AnimalHandler anHandle = new AnimalHandler();
        anHandle.makeAnimalSound(new Dog());
        anHandle.makeAnimalSound(new Cat());

    }
}
