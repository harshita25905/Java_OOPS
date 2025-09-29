package pTwo;

import pOne.S1;

class Parent {
    public int age = 50;
    protected String name = "Harshit";
    private String secret = "xyz";

    public void display() {
        System.out.println("Parent display");
    }

    private void hidden() {
        System.out.println("Parent hidden method");
    }

    public static void staticMethod() {
        System.out.println("Static method of parent");
    }

    final void finalMethod() {
        System.out.println("Final method of parent");
    }
}

class Child extends Parent {
    public void show() {
        // Accessing protected member from parent
        System.out.println("Name: " + name);
        // System.out.println("Secret: " + secret); // This would cause a compile error
    }

    @Override
    public void display() {
        System.out.println("child display");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
        c.display();
        c.finalMethod();
        Parent.staticMethod();

        // Accessing members from another package
        S1 s = new S1();
        // System.out.println(s.name); // This would cause a compile error because name is protected
    }
}
