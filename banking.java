class banking {
    private double balance;

    // Constructor
    banking(double b) {
        if (b >= 0) {
            balance = b;
        } else {
            balance = 0;
        }
    }

    void deposit(double amt) {
        if (amt > 0) {
            balance = balance + amt;
            System.out.println("Amount deposited: " + amt);
        } else {
            System.out.println("Invalid amount");
        }
    }

    void withdraw(double amt) {
        if (amt > balance) {
            System.out.println("Not enough balance to withdraw: " + amt);
        } else if (amt <= 0) {
            System.out.println("Invalid amount");
        } else {
            balance = balance - amt;
            System.out.println("Amount withdrawn: " + amt);
        }
    }

    double checkBalance() {
        return balance;
    }
}

public class Main { // Changed from 'main' to 'Main'
    public static void main(String[] args) {
        BankAccount obj = new BankAccount(1000);

        obj.deposit(200);   // Balance becomes 1200
        obj.withdraw(500);  // Balance becomes 700
        obj.withdraw(1000); // Triggers "Not enough balance"

        System.out.println("Final Balance: " + obj.checkBalance());
    }
}

