

// A functional interface can have additional methods as long as it has exactly one abstract method.

@FunctionalInterface
interface Message {
    void send();
    
    default void showStatus() {
        System.out.println("Message is ready");
    }

    public static void showInfo() {
        System.out.println("Message Service");
    }
}

public class Functional2 {
    public static void main(String[] args) {
        Message msg = new Message() {
            @Override
            public void send() {
                System.out.println("Message sent");
            }
        };

        msg.send();
        msg.showStatus();
        Message.showInfo();

    }
}