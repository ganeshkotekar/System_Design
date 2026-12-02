package com.example.uml_diagram;

// Signature Rule
//a Method Arguement Rule states that the signature of an overriding method must be compatible with
// the signature of the method it overrides. This means that the overriding method must have the same
// name, return type, and parameter types as the method it overrides. If the overriding method has a
// different signature, it will not be considered an override and will instead be treated as a new
// method.
// which means what mparent class have the paramenter same parameter needs to be given to child class

class parent{
    void display(String name){
        System.out.println("Parent class display method: " + name);
    }
}

class child extends parent{
    @Override
    void display(String name){
        System.out.println("Child class display method : "+ name);
    }
}

public class MethodArgumentRule {
    public static void main(String[] args) {

        parent p = new child();;
//        child c = new child();

        p.display("Karuna");
//        c.display("Ganesh");

    }

}

