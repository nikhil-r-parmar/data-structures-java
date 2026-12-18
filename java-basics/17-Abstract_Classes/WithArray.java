
// Abstract Class with an Array of References

abstract class Appliance {
    String name;

    Appliance(String name) {
        this.name = name;
    }

    public abstract void turnOn();

    public void displayName() {
        System.out.println("Appliance: " + name);
    }
}

class WashingMachine extends Appliance {
    WashingMachine(String name) {
        super(name);
    }

    public void turnOn() {
        System.out.println("Washing machine is running");
    }
}

class Refrigerator extends Appliance {
    Refrigerator(String name) {
        super(name);
    }

    public void turnOn() {
        System.out.println("Refrigerator is cooling");
    }
}

public class WithArray {
    public static void main(String[] args) {
        Appliance[] appliances = {
            new WashingMachine("LG Washing Machine"),
            new Refrigerator("Samsung Refrigerator"),
            new WashingMachine("Whirlpool Washing Machine")
        };

        for(Appliance appliance : appliances) {
            appliance.displayName();
            appliance.turnOn();
        }
        
    }
}
