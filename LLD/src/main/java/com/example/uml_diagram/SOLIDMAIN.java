package com.example.uml_diagram;

import java.util.ArrayList;
import java.util.List;

// This is Single Responsibility Principle

class Product{
    public String name;
    public double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }
}

// here we are writing only 1 method in 1 class as it is Single Responsibilty principle
class  ShopppingCart{
    private List<Product> products = new ArrayList<>();

    public void setProduct(Product p){
        // logic to add product to shopping cart
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public double calculateTotalPrice(){
        double total = 0;
        for (Product p : products) {
            total += p.price;
        }
        return total;
    }
}

class ShoppingCartInvoicePrinter{
    //Keep an referce of which class u need

    private ShopppingCart cart;

    public ShoppingCartInvoicePrinter(ShopppingCart cart) {
        this.cart = cart;
    }

    void printInvoice() {
        System.out.println("Invoice printing of materials");

        for (Product p : cart.getProducts()) {
            System.out.println("Product Name: " + p.name);
            System.out.println("Product Price: " + p.price);
        }

        System.out.println("Total Price: " + cart.calculateTotalPrice());
    }

}

class ShoppingCartStorage{
    private ShopppingCart cart;

    public ShoppingCartStorage(ShopppingCart cart) {
        this.cart = cart;
    }

    public void saveToDatabase() {
        System.out.println("Saving shopping cart to database...");
    }
}


public class SOLIDMAIN {
    public static void main(String[] args) {
        Product product1 = new Product("Laptop", 10.0);
        Product product2 = new Product("Mouse", 20.0);
        Product product3 = new Product("Earphones", 30.0);

        ShopppingCart cart = new ShopppingCart();
        cart.setProduct(product1);
        cart.setProduct(product2);
        cart.setProduct(product3);

        ShoppingCartInvoicePrinter invoicePrinter = new ShoppingCartInvoicePrinter(cart);
        invoicePrinter.printInvoice();

        ShoppingCartStorage storage = new ShoppingCartStorage(cart);
        storage.saveToDatabase();

//// calling all products
//        ShoppingCartViewer viewer = new ShoppingCartViewer(cart);
//        System.out.println("---------------------------------") ;
//        System.out.println("Calling All products") ;
//        viewer.displayAllProducts();
    }
}

