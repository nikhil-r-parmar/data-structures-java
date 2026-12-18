
// An interface can contain a default method with a method body.

interface Vehicle {
    void start();

    default void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Vehicle Started");
    }
}

class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike Started");
    }

    @Override
    public void stop() {
        System.out.println("Bike Stopped");
    }
}

public class DefaultMethod {
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();

        car.start();
        car.stop();

        bike.start();
        bike.stop();

    }    
}
