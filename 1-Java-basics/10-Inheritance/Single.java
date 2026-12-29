
// Create a Vehicle superclass and a Car subclass.

class Vehicle {
    private String brand;
    private int speed;

    public void setDetails(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public void setNoOfDoors(int doors) {
        numberOfDoors = doors;
    }

    public int getNoOfDoors() {
        return numberOfDoors;
    }
}

public class Single {
    public static void main(String[] args) {

        Car c = new Car();

        c.setDetails("Toyota", 120);
        c.setNoOfDoors(4);

        System.out.println("Brand: " + c.getBrand());
        System.out.println("Speed: " + c.getSpeed());
        System.out.println("Number of Doors: " + c.getNoOfDoors());
        
    }
}
