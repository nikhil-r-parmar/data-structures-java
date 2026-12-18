
// Create two interfaces named BasicVehicle and AdvancedVehicle.
// AdvancedVehicle must extend BasicVehicle.

interface BasicVehicle {
    void start();
}

interface AdvancedVehicle extends BasicVehicle {
    void enableGPS();
}

class SmartCar implements AdvancedVehicle {
    @Override
    public void start() {
        System.out.println("Vehicle started");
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
