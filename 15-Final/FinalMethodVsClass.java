
// Create a Java program demonstrating final methods and final classes.

class Vehicle {

    // final method cannot overrided because it declared final which means declared only once.
    public final void displayBrand() {
        System.out.println("Vehicle Brand: Toyota");
    }
}

class Car extends Vehicle {
    public void displayModel() {
        System.out.println("Car Model: Fortuner");
    }
}

// final class cannot overrided because it declared final which means declared only once.
final class Bank {
    public void displayBank() {
        System.out.println("Bank: SBI");
    }
}

public class FinalMethodVsClass {
    public static void main(String[] args) {
        Car car = new Car();
        car.displayBrand();
        car.displayModel();

        Bank b = new Bank();
        b.displayBank();

    }
}
