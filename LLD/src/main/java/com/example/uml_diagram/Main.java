package com.example.uml_diagram;

public class Main {
    public static void main(String[] args){
        ManualCar car = new ManualCar();
        car.changeGear();

        ELectricCar car1 = new ELectricCar();
        car1.Charging();


    }
}


class Car{
    void startCar(){
        System.out.println("Car Started");
    }
}

class ManualCar extends Car{
    private final Car car = new Car();

    void changeGear(){
        car.startCar();;
        System.out.println("Gear Shifted Manually");
    }
}

class ELectricCar extends Car{
    private final Car car = new Car();

    void Charging(){
        car.startCar();
        System.out.println("charging started");
    }
}


