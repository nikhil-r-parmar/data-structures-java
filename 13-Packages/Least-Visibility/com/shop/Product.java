
package com.shop;

public class Product {
    private int price;
    
    Product(int price){
        this.price = price;
    }

    public void displayPrice() {
        System.out.println("Product Price: " + price);
    }
}
