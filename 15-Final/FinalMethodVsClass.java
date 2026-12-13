
// Create a Java program demonstrating final methods and final classes.

class Vehicle {
    public final void displayBrand() {
        System.out.println("Vehicle Brand: Toyota");
    }
}

class Car extends Vehicle {
    public void displayModel() {
        System.out.println("Car Model: Fortuner");
    }
}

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
