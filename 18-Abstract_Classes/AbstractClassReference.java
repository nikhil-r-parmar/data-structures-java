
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

public class AbstractClassReference {
    public static void main(String[] args) {
        
    }
}
