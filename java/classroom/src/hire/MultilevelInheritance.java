package hire;

// Parent class
class A {
    String name = "Harshit";
    int roll = 1;

    void show() {
        System.out.println("Parent Class A");
        System.out.println("Name: " + name + ", Roll: " + roll);
    }
}

// Child class B inheriting from A
class B extends A {
    void display() {
        System.out.println("Child Class B");
    }
}

// Grandchild class C inheriting from B
class C extends B {
    void add() {
        System.out.println("Grandchild Class C method");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        // Create an object of the grandchild class
        C obj = new C();
        
        // Access methods from all three classes
        obj.show();    // From class A
        obj.display(); // From class B
        obj.add();     // From class C
    }
}
