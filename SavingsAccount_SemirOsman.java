public class SavingsAccount_SemirOsman extends BankAccount_SemirOsman {

    // constructor using super to call parent
    public SavingsAccount_SemirOsman(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // override withdraw method
    @Override
    public void withdraw(double amount) {
        double newBalance = getBalance() - amount;

        if (newBalance < 50) {
            System.out.println("Withdrawal denied! Balance cannot go below $50.");
        } else {
            super.withdraw(amount);
        }
    }
}
