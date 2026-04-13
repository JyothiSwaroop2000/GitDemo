package Brushup;
public class Bank {

    static double balance = 10000.0;

    public static void main(String[] args) {

        System.out.println("Welcome to Java Bank");
        showBalance();

        deposit(3000);
        withdraw(2000);
        withdraw(15000); // Insufficient balance case

        showBalance();
        transactionType("DEPOSIT");
        transactionType(1);
    }

    // Method to show balance
    public static void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Deposit method
    public static void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw method
    public static void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Method Overloading using String
    public static void transactionType(String type) {
        System.out.println("Transaction Type: " + type);
    }

    // Method Overloading using int + switch
    public static void transactionType(int type) {
        switch (type) {
            case 1:
                System.out.println("Transaction Type: DEPOSIT");
                break;
            case 2:
                System.out.println("Transaction Type: WITHDRAW");
                break;
            default:
                System.out.println("Unknown Transaction");
        }
    }
}
