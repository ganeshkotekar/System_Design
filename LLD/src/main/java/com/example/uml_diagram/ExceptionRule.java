package com.example.uml_diagram;
//Signature Rule
//c. Exception Rule : states what parent is been throwed exception same or narrow can throw child but not broder
//eg : Exception -> IOException -> FileNotFoundException expected
// IOException -> Exception : not allowed because IOexcpetion is child but Exception is parent so we cannot go up but can create narrow

import java.io.FileNotFoundException;
import java.io.IOException;

class Parent{
    void eat() throws IOException{
        System.out.println("Parent class eat method");
    }
}

class children extends Parent{
    @Override
    void eat() throws FileNotFoundException{
        System.out.println("Child class eat method");
    }
}

class GrandChild extends children{
    @Override
    void eat() throws FileNotFoundException{
        System.out.println("GrandChild class eat method");
    }
}
//This cannot be thrown so only child class can call sub child class but not parent to grandparent class
//class GrandParent extends  Parent{
//    @Override
//    void  eat() throws Exception{
//        System.out.println("GrandParent class eat method");
//    }
//}

public class ExceptionRule {
    public static void main(String[] args) throws IOException {
        Parent p = new children();
        p.eat();

        children c = new GrandChild();
        c.eat();
    }
}
