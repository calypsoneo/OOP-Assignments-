package banking;

public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(
            "ACC101", "Brian", "Savings", 1000
        );

        account1.displayAccountDetails();

        System.out.println("--- Deposit ---");
        account1.deposit(500);
        System.out.println("Balance: " + account1.getBalance());

        System.out.println("--- Withdrawal ---");
        account1.withdraw(200);
        System.out.println("Balance: " + account1.getBalance());
    }
}