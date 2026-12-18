
// - A subclass can declare a field with the same name as a superclass field.
// - This is called field hiding.
// - super.fieldName accesses the superclass field.
// - this.fieldName accesses the subclass field.
// - Both fields exist separately.

class Vehicle {
    String brand = "Toyota";
}

class Car extends Vehicle {
    private String brand = "BMW";

    public void displayBrand() {
        System.out.println("Vehicle Brand: " + super.brand);
        System.out.println("Car Brand: " + this.brand);
    }
}

public class HiddenSuperClass {
    public static void main(String[] args) {
        Car c = new Car();
        c.displayBrand();
    }
}
