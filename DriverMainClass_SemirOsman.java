import java.util.Scanner;

public class DriverMainClass_SemirOsman {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Run 1: Create Bank Account and deposit
        System.out.println("Run 1: Create a Bank Account");
        System.out.print("Enter account number: ");
        int accNo = input.nextInt();

        System.out.print("Enter initial balance: ");
        double balance = input.nextDouble();

        BankAccount_SemirOsman account1 = new BankAccount_SemirOsman(accNo, balance);

        System.out.print("Enter amount to deposit: ");
        double depositAmount = input.nextDouble();

        account1.deposit(depositAmount);
        System.out.println("New balance after depositing: $" + account1.getBalance());
        System.out.println("--------------------------------------");

        // Run 2: Withdraw 600
        System.out.println("Run 2: Withdraw $600 from account");
        account1.withdraw(600);
        System.out.println("New balance after withdrawing: $" + account1.getBalance());
        System.out.println("--------------------------------------");

        // Run 3: Withdraw 2500 (to test balance limit)
        System.out.println("Run 3: Withdraw $2500 from account");
        account1.withdraw(2500);
        System.out.println("New balance after withdrawing: $" + account1.getBalance());
        System.out.println("--------------------------------------");

        input.close();
    }
}
