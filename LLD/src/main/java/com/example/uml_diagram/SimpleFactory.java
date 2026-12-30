package com.example.uml_diagram;

interface Burger{
    void prepare();
}

class VegBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Veg Burger");
    }
}

class NonVegBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Non Veg Burger");
    }
}


//client class
class BurgerFactory{
    public Burger createburger(String type){
        if (type.equalsIgnoreCase("veg")){
            return new VegBurger();
        }else if(type.equalsIgnoreCase("nonveg")){
            return new NonVegBurger();
        }else{
            throw new IllegalArgumentException("Unknown burger type: " + type);
    }
}

public static class SimpleFactory {
        public static void main(String[] args){
            // call 1st client
            BurgerFactory burgerFactory = new BurgerFactory();
            // call my Burger class
            Burger burger = burgerFactory.createburger("nonveg");
            burger.prepare();
        }


}
}
