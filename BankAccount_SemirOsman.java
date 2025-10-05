public class BankAccount_SemirOsman {

    // attributes
    private final int accountNumber;
    private double balance;

    // constructor
    public BankAccount_SemirOsman(int accountNumber, double balance) {
        if (accountNumber <= 0) {
            this.accountNumber = 9999; // default if invalid
        } else {
            this.accountNumber = accountNumber;
        }

        if (balance < 0) {
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    // deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Invalid withdraw amount.");
        }
    }

    // getter for balance
    public double getBalance() {
        return balance;
    }

    // display account info
    public void showInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }
}
