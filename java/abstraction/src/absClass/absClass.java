package absClass;

// Abstract class representing a generic vehicle
abstract class Vehicle {
    // Abstract methods that must be implemented by subclasses
    abstract void start();
    abstract void brake();
}

class Car extends Vehicle {
    // Providing implementation for the abstract methods
    void start() {
        System.out.println("Car : starts");
    }

    void brake() {
        System.out.println("Car : Applies Brakes");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike : Starts");
    }

    void brake() {
        System.out.println("Bike : Applies Brakes");
    }
}

public class absClass {
    public static void main(String[] args) {
        // Creating objects of concrete classes
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        // Calling the methods
        v1.start();
        v1.brake();
        
        v2.start();
        v2.brake();
    }
}
