
// Abstract Class Reference and Upcasting

abstract class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    abstract void startEngine();

    public void displayBreand() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle{
    Car(String brand) {
        super(brand);
    }

    public void startEngine() {
        System.out.println("Car engine started...");
    }
}

class Bike extends Vehicle{
    Bike(String brand) {
        super(brand);
    }

    public void startEngine() {
        System.out.println("Bike engine started...");
    }
}


public class AbstractClassReference {
    public static void main(String[] args) {
        Vehicle vehicle = new Car("Toyota");
        vehicle.displayBreand();
        vehicle.startEngine();

        Vehicle vehicle2 = new Bike("Honda");
        vehicle2.displayBreand();
        vehicle2.startEngine();
        
    }
}
