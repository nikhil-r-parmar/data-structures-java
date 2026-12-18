
// A class can have multiple constructors with different parameter lists.
// Java chooses the constructor based on the arguments provided during object creation.

class Product {
    int productId;
    int price;

    Product() {
        productId = 100;
        price = 500;
    }

    Product(int id) {
        productId = id;
        price = 500;
    }

    Product(int id, int amount) {
        productId = id;
        price = amount;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Price: " + price);
    }
}

public class MultipleConstructors {
    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product(200);
        Product p3 = new Product(300, 1500);

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
        
    }
}
