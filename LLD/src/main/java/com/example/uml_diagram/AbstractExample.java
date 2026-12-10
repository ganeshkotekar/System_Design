package com.example.uml_diagram;

abstract class humanBeing{
//1. constructor can be written in abstract class
    void dance(){
        System.out.println("Human can dance");
    }

    void walk(){
        System.out.println("Human can walk");
    }
//her we can write busdiness logic  we cannot leave blank
    void think() {
        System.out.println("Human can think");
    }

    void eat(){
        System.out.println("Human can eat");
    }
}

abstract class Robots{
// Constructor
    void dance(){
        System.out.println("Robots can dance");
    }

    void walk(){
        System.out.println("Robots can walk");
    }

    void eat(){
        System.out.println("Robots cant eat");
    }

}

class childClass1 extends humanBeing{
    @Override
    void dance(){
        System.out.println("childClass1 can dance");
    }
    @Override
    void walk(){
        System.out.println("childClass1 can walk");
    }

}

class childClass2 extends Robots{
//    @Override
//    void dance(){
//        System.out.println("childClass2 can dance");
//    }

}



public class AbstractExample {
    public static void main(String[] args){
    humanBeing h1 = new childClass1();
    h1.dance();//childClass1 can dance
    h1.walk();//childClass1 can walk
    Robots r1 = new childClass2();
    r1.dance();//Robots can dance
    r1.eat();//Robots cant eat
    }

}
