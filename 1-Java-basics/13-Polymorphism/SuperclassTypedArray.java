
// Create an array of Animal references that stores different subclass objects.

public class SuperclassTypedArray {
    public static void main(String[] args) {
        Animal[] animals = new Animal[3];

        animals[0] = new Dog();
        animals[1] = new Cat();
        animals[2] = new Dog();

        for(Animal animal : animals){
            animal.makeSound();
        }

    }
}
