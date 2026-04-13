package Brushup;

public class ATM {

    static int correctPin = 1234;
    static double balance = 10000;

    public static void main(String[] args) {

        int enteredPin = 1234;
        int choice = 1;

        if (enteredPin == correctPin) {
            System.out.println("PIN Verified Successfully");

            while (choice != 4) {
                showMenu();
                choice++;

                switch (choice) {
                    case 1:
                        showBalance();
                        break;
                    case 2:
                        deposit(2000);
                        break;
                    case 3:
                        withdraw(3000);
                        break;
                    case 4:
                        System.out.println("Thank you for using ATM");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            }
        } else {
            System.out.println("Incorrect PIN");
        }
    }

    // Display ATM Menu
    public static void showMenu() {
        System.out.println("\nATM MENU");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }

    // Show balance
    public static void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Deposit money
    public static void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        }
    }

    // Withdraw money
    public static void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

