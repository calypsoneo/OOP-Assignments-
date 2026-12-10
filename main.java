package banking;

public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("ACC101", "Brian", "Savings", 1000.0);
        BankAccount account2 = new BankAccount("ACC102", "Kevin", "Current", 2500.0);

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        account1.deposit(500.0);
        account2.withdraw(300.0);

        account1.withdraw(5000.0);
        account2.deposit(-100.0);

        account1.setAccountHolder("Brian Mwangi");
        System.out.println(account1.getAccountHolder());
        System.out.println(account2.getBalance());
    }
}


  







