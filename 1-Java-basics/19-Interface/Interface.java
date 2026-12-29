
// Create an interface named MessageSender that defines a method named send().
// Create two classes, EmailSender and SMSSender, that implement this interface.
// Each class must provide its own implementation of send().

interface MessageSender {
    void send();
}

class EmailSender implements MessageSender {
    @Override
    public void send() {
        System.out.println("Email message sent");
    }
}

class SMSSender implements MessageSender {
    @Override
    public void send() {
        System.out.println("SMS message sent.");
    }
}

public class Interface {
    public static void main(String[] args) {
        EmailSender email = new EmailSender();
        SMSSender sms = new SMSSender();

        email.send();
        sms.send();
    }
}
