package classroom;

class A {
    String name = "Harshit";
    int roll = 1;

    void show() {
        System.out.println("Parent Class A");
    }
}

class B extends A {
    void display() {
        System.out.println("Child class B");
    }
}

class C extends B {
    void add() {
        System.out.println("Grandchild class C");
    }
}

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        C c = new C();
        System.out.println(c.name);
        c.show();
        c.display();
        c.add();
    }
}
