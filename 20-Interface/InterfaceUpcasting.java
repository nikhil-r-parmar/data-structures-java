
// Create an interface named Payment with an abstract method pay().
// Create two classes, CreditCard and UPI, implementing Payment.

interface Payment {
    void pay();
}

class CreditCard implements Payment{
    @Override
    public void pay() {
        System.out.println("Paymend done using credit card");
    }
}

class UPI implements Payment{
    @Override
    public void pay() {
        System.out.println("Paymend done using UPI");
    }
}

public class InterfaceUpcasting {
    public static void main(String[] args) {
        Payment pay = new CreditCard();
        Payment pay2 = new UPI();

        Payment[] payments = {
            pay, pay2,
            new CreditCard()
        };

        for (Payment payment : payments) {
            payment.pay();
        }
        
    }
}
