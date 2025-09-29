package polymorphism;

// Class demonstrating method overloading
class Bank {
    // Method to deposit by cash
    void deposit(int amt) {
        System.out.println("Deposit of " + amt + " by cash");
    }

    // Overloaded method to deposit by cheque
    void deposit(int amt, String cheque) {
        System.out.println("Deposit of " + amt + " by cheque: " + cheque);
    }

    // Overloaded method to deposit by UPI
    void deposit(int amt, String upiid, String name) {
        System.out.println("Deposit of " + amt + " by UPI to " + name + " (" + upiid + ")");
    }
}

public class CompileTimePolymorphism {
    public static void main(String[] args) {
        Bank b = new Bank();
        
        // Calling the different deposit methods
        b.deposit(1000);
        b.deposit(10000, "CHQ12345");
        b.deposit(100000, "Harshit@upi", "Harshit");
    }
}
