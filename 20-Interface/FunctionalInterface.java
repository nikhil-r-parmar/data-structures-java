
// A functional interface contains exactly one abstract method.

@FunctionalInterface
interface Greeting {
    void sayHello();
}

class GreetingDemo implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("Hello, Nikhil!");
    }
}

public class FunctionalInterface {
    public static void main(String[] args) {
        
    }    
}
