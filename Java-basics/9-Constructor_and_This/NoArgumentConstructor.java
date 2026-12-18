
// A no-argument constructor is a constructor written by the programmer that takes no parameters.

class Product {
    int productId;
    int price;

    Product() {
        productId = 501;
        price = 1500;
    }

    public void displayDetails() {
        System.out.println("Product Id: " + productId);
        System.out.println("Price: " + price);
    }
}

public class NoArgumentConstructor {
    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product();

        p1.displayDetails();
        p2.displayDetails();
        
    }
}
