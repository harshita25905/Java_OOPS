package hello;

class Today {
    String name;
    int roll;

    Today(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll: " + roll);
    }
}

public class TodayDemo {
    public static void main(String[] args) {
        Today t1 = new Today("sefes", 99);
        t1.display();
        t1.name = "dfdf";
        t1.display();
    }
}
