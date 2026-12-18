
// An interface can contain a default method with a method body.

interface Calculator {
    void add(int a, int b);

    static void showInfo() {
        System.out.println("Simple Calculator");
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

public class StaticMethod {
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();

        car.start();
        car.stop();

        bike.start();
        bike.stop();

    }    
}
