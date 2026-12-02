package com.example.uml_diagram;

// Signature Rule
// b. Return Type Rule
// This states that what return type has the parent class has the same child class should have
// child class can go narrow like animal > dog > puppies but not animal > organism

class Animal{
    Animal getAnimal(){
        System.out.println("Parent class with return animal is been called");
        return new Animal();
    }
}

class Dog extends Animal{
    Dog getAnimal(){
        System.out.println("child class has been called");
        return new Dog();
    }
}


public class ReturnTypeRule {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.getAnimal();
 // This cannot be done because dog is a Animal but Animal is not a dog
//        Dog d = new Animal();
//        d.getAnimal();
    }
}
