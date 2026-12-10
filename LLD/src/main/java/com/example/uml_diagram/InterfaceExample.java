package com.example.uml_diagram;


interface Human{
    //Interface cannot have bod if they need it should be keep default
    void dance();
    void walk();
    void eat();

}

interface  Robot1{

    void  dance();
    void walk();
    void eat();

}

class GaneshHuman implements Human{
// In Interface you need to implement all methods which are there if you dont implement it will throw error
    @Override
    public void dance() {
        System.out.println("ganesh is dancing");
    }

    @Override
    public void walk() {
        System.out.println("ganesh is walking");    }


    @Override
    public void eat() {
        System.out.println("ganesh is eating");
    }
}

class  chittiRobo implements Robot1{

    @Override
    public void dance() {
        System.out.println("chitti is dancing");
    }

    @Override
    public void walk() {
        System.out.println("chitti is eating");
    }

    @Override
    public void eat() {
        System.out.println("chitti cannot eat because he is robot");
    }
}


public class InterfaceExample {
    public static void main(String[] args){
        Robot1 r1 = new chittiRobo();
        r1.dance();
        r1.eat();
        Human g1 = new GaneshHuman();
        g1.dance();
        g1.eat();

    }
}
