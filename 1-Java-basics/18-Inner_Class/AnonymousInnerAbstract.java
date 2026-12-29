
// Anonymous Inner Class with Abstract Class

abstract class Notification {
    String receiver;

    Notification(String receiver) {
        this.receiver = receiver;
    }

    public abstract void send();

    public void displayReceiver() {
        System.out.println("Receiver: " + receiver);
    }
}

public class AnonymousInnerAbstract {
    public static void main(String[] args) {

        Notification notify = new Notification("Nikhil") {
            @Override
            public void send() {
                System.out.println("Notification send successfully");
            }
        };

        notify.displayReceiver();
        notify.send();
        
    }
}
