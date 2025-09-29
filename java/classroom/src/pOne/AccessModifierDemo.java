package pOne;

// Public class accessible from other packages
public class S1 {
    protected String name = "Harshit";
    protected int roll = 100;

    protected void display() {
        System.out.println("Name: " + name + ", Roll: " + roll);
    }
}

public class AccessModifierDemo {
    public static void main(String[] args) {
        System.out.println("Package pOne and class main with a protected class S1");
        S1 s = new S1();
        s.display();
    }
}
