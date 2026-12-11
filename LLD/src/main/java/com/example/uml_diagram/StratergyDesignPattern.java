package com.example.uml_diagram;

//Stratergy Design Pattern : Rather wi writing boiler plate or writing similar function in all actions wherever needed
// which causes lenghty code and increaase in time complexity and not the best practise
// SO here Stratergy Design Pattern  comes into picture it divide all seperate patterns like if you need walking functionality
//write interface of walkable and define walk method and implement in child class in deferent behaviours and write logic wrt to their behaviour
//same way write to ask amny functions like flyable/Eatable /........
//Then create an client to call all interfaces and make an constructor and write one single method whhere it can call all the interfaces and their methods and then in main class create an object of client and call the method to get all the functionality
// then make object in main n call client method

//Instead of writing multiple if-else conditions, we create separate classes for different behaviours and choose which behaviour to execute at runtime.

// --- Strategy Interface for Walk ---
interface walkable{
    void work();
}

class NormalWalk implements walkable{
    @Override
    public void work() {
        System.out.println("Normal Walk");
    }
}

class NoWalk implements walkable{
    @Override
    public void work() {
        System.out.println("No Walk");
    }
}

// --- Strategy Interface for talk ---
interface Talkable{
    void talk();
}

class NormalTalk implements Talkable{
    @Override
    public void talk() {
        System.out.println("Normal Talk");
    }
}

class Notalk implements Talkable{

    @Override
    public void talk() {
        System.out.println("This type of robots wont Talk");
    }
}

// --- Strategy Interface for Fly ---
interface  Flyable{
    void fly();
}

class NormalFly implements Flyable{
    @Override
    public void fly() {
        System.out.println("Normal Fly");
    }
}

class NoFly implements Flyable{

    @Override
    public void fly() {
        System.out.println("this Type of robots wont Fly");
    }
}

//Create an client class

abstract class Robotics{
    protected walkable walkBehaviour;
    protected Talkable talkBehaviour;
    protected Flyable flyable;

    public Robotics(walkable w, Talkable t, Flyable f) {
        this.walkBehaviour = w;
        this.talkBehaviour = t;
        this.flyable = f;
    }

    public void performWalk() {
        walkBehaviour.work();
    }
    public void performTalk(){
        talkBehaviour.talk();
    }
    public void performFly(){
        flyable.fly();
    }

}

class ComanionRobot extends Robotics{
    public ComanionRobot(walkable w, Talkable t, Flyable f) {
        super(w, t, f);
    }
}

class WorkerRobot extends Robotics{
    public WorkerRobot(walkable w, Talkable t, Flyable f) {
        super(w, t, f);
    }
}



public class StratergyDesignPattern {
    public static void main(String[] args){

        Robotics robot1 = new ComanionRobot(new NormalWalk(), new NormalTalk(), new NormalFly());
        robot1.performWalk();
        robot1.performTalk();
        robot1.performFly();

        System.out.println("-----------------------------------------------------");

        Robotics robot2 = new WorkerRobot(new NoWalk(), new Notalk(), new NoFly());
        robot2.performWalk();
        robot2.performTalk();
        robot2.performFly();
    }
}
