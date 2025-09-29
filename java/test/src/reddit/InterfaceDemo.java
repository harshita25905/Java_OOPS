package reddit;

// Interface defining the Animal behavior
interface Animal {
    public void weight();
    public void type();
}

// Whale class implementing the Animal interface
class Whale implements Animal {
    public void weight() {
        System.out.println("Weight: < 200 tons");
    }

    public void type() {
        System.out.println("Type: Mammal");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Whale w = new Whale();
        w.weight();
        w.type();
    }
}
