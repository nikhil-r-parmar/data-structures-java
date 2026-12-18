
// An interface can contain a default method with a method body.

interface Vehicle {
    void start();

    default void stop() {
        System.out.println("Vehicle Stopped");
    }
}

public class DefaultMethod {
    public static void main(String[] args) {
        
    }    
}
