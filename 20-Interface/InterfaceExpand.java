
// Create two interfaces named BasicVehicle and AdvancedVehicle.
// AdvancedVehicle must extend BasicVehicle.

interface BaseVehicle {
    void start();
}

interface AdvancedVehicle extends BaseVehicle {
    void enableGPS();
}

class SmartCar implements AdvancedVehicle {
    @Override
    public void start() {
        System.out.println("Vehicle Started");
    }

    @Override
    public void enableGPS() {
        System.out.println("GPS enabled");
    }
}

public class InterfaceExpand {
    public static void main(String[] args) {
        SmartCar car = new SmartCar();
        car.start();
        car.enableGPS();
    }
}
