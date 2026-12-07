package com.example.uml_diagram;
//Interface Segeregation Principle : Here dont force client to implement the class/method which are of no use


interface workable{
    public void work();
}

interface eatable{
    public void eat();
}

class Developer implements workable,eatable{

    @Override
    public void work(){
        System.out.println("Developer is working");
    }

    @Override
    public void eat(){
        System.out.println("Developer is eating");
    }
}
// Here i just implemented workable because robot cannot eat and that method if i call that doesnot works out so i just called workable
// call only class which are needed
class Robot implements workable{

    @Override
    public void work(){
        System.out.println("Robot is working");
    }
}

public class InterfaceSegregationPrinciple {
    public static void main(String[] args) {
        Developer dev = new Developer();
        dev.work();
        dev.eat();

        Robot robot = new Robot();
        robot.work();

    }
}
