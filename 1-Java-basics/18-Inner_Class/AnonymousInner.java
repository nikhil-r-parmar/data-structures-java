
// - An anonymous inner class is a class without a name.
// - It is declared and instantiated in a single expression.
// - It can extend an existing concrete or abstract class.
// - You can override a method directly inside its body.
// - It is useful when you need a one-time customized implementation.

class Greeting {
    public void sayHello() {
        System.out.println("Hello from Greeting");
    }
}

public class AnonymousInner {
    public static void main(String[] args) {
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from Anonymous Inner Class");
            }
        };

        greet.sayHello();
        
    }
}
