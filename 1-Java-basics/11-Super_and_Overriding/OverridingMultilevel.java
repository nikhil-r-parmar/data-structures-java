
class Animal {
    public void makeSound() {
        System.out.println("Animal Makes Sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog Makes Sound");
    }
}

class Puppy extends Dog {
    @Override
    public void makeSound() {
        System.out.println("Puppy Makes Sound");
    }
}

public class OverridingMultilevel {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.makeSound();
    }
}
