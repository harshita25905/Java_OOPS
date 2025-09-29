package hello;

class Machine {
    String motor;
    int hp;
    int consumption;
    float efficiency;

    Machine(String motorName, int hp, int consumption, float efficiency) {
        this.motor = motorName;
        this.hp = hp;
        this.consumption = consumption;
        this.efficiency = efficiency;
    }

    // Method to calculate kWh with a default multiplier
    int kwh() {
        return hp * 732;
    }

    // Overloaded method to calculate kWh with a custom multiplier
    int kwh(int mul) {
        return hp * mul;
    }
}

public class MachineDemo {
    public static void main(String[] args) {
        Machine m1 = new Machine("car", 2, 32, 10);

        System.out.println("Motor: " + m1.motor);
        System.out.println("kWh (default): " + m1.kwh());
        System.out.println("kWh (custom): " + m1.kwh(1000));
    }
}
