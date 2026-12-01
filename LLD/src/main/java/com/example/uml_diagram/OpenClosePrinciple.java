package com.example.uml_diagram;


import java.util.ArrayList;
import java.util.List;

class Product1{
    public String name;
    public double price;

    public Product1(String name, double price){
        this.name = name;
        this.price = price;
    }
}

// here we are writing only 1 method in 1 class as it is Single Responsibilty principle
class  ShopppingCart1{
    private List<Product1> products = new ArrayList<>();

    public void setProduct(Product1 p){
        // logic to add product to shopping cart
        products.add(p);
    }

    public List<Product1> getProducts() {
        return products;
    }

    public double calculateTotalPrice(){
        double total = 0;
        for (Product1 p : products) {
            total += p.price;
        }
        return total;
    }
}

class ShoppingCartInvoicePrinter1{
    //Keep an referce of which class u need

    private ShopppingCart1 cart;

    public ShoppingCartInvoicePrinter1(ShopppingCart1 cart) {
        this.cart = cart;
    }

    void printInvoice() {
        System.out.println("Invoice printing of materials");

        for (Product1 p : cart.getProducts()) {
            System.out.println("Product Name: " + p.name);
            System.out.println("Product Price: " + p.price);
        }

        System.out.println("Total Price: " + cart.calculateTotalPrice());
    }

}

//here we needd to create an interface and write the method and other class implemnts/extracts
//the main class as ShoppingCartStorage1 to savetopostgress and save to savetomongo so now
// open close principle follows like open for extension means interface created and it is been extracted
// close for modification : in same class you cannot modify rather call/implement it and do some modification
//which doesnot effects the main class

interface ShoppingCartStorage1 {
    void save(ShopppingCart1 cart1);
}

 class savetoPostGress implements ShoppingCartStorage1 {

    @Override
    public void save(ShopppingCart1 cart1){
        System.out.println("Saving to PostGress");
    }
}

class savetoMongo implements ShoppingCartStorage1 {

    @Override
    public void save(ShopppingCart1 cart1) {
        System.out.println("Saving to Mongo");
    }
}

class savetoSQL implements ShoppingCartStorage1{

    @Override
    public void save(ShopppingCart1 cart1){
        System.out.println("Saving to SQL");
    }
}

public class OpenClosePrinciple {
    public static void main(String[] args) {
        Product1 product1 = new Product1("Laptop", 10.0);
        Product1 product2 = new Product1("Mouse", 20.0);
        Product1 product3 = new Product1("Earphones", 30.0);

        ShopppingCart1 cart = new ShopppingCart1();
        cart.setProduct(product1);
        cart.setProduct(product2);
        cart.setProduct(product3);

        ShoppingCartInvoicePrinter1 invoicePrinter = new ShoppingCartInvoicePrinter1(cart);
        invoicePrinter.printInvoice();

        ShoppingCartStorage1 PostGress = new savetoPostGress();
        ShoppingCartStorage1 Mongo = new savetoMongo();
        ShoppingCartStorage1 SQL = new savetoSQL();

        PostGress.save(cart);
        Mongo.save(cart);
        SQL.save(cart);



    }
}


