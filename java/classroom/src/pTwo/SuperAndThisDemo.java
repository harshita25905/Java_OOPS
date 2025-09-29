package pTwo;

import pOne.S1;

class Parent {
    String name = "Harshit";

    Parent() {
        System.out.println("Parent class constructor");
    }

    void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {
    String name = "dh";

    Child() {
        super(); // Calling parent class constructor
    }

    void play() {
        System.out.println("Child name: " + this.name);
        System.out.println("Parent name: " + super.name);
        super.display(); // Calling parent class method
    }
}

public class SuperAndThisDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.play();
    }
}
