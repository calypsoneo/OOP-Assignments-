
package banking;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        accountNumber = "UNASSIGNED";
        accountHolder = "Unknown";
        accountType = "Savings";
        balance = 0.0;
    }

    // Parameterized constructor
    public BankAccount(String number, String holder,
                       String type, double initialBalance) {
        this();

        setAccountNumber(number);
        setAccountHolder(holder);
        setAccountType(type);

        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative.");
        } else {
            balance = initialBalance;
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountNumber(String number) {
        if (number == null || number.trim().isEmpty()) {
            System.out.println("Account number cannot be empty.");
            return;
        }

        accountNumber = number;
    }

    public void setAccountHolder(String holder) {
        if (holder == null || holder.trim().isEmpty()) {
            System.out.println("Account holder cannot be empty.");
            return;
        }

        accountHolder = holder;
    }

    public void setAccountType(String type) {
        if (type == null ||
            (!type.equalsIgnoreCase("Savings") &&
             !type.equalsIgnoreCase("Current"))) {
            System.out.println("Invalid account type.");
            return;
        }

        accountType = type;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        balance = balance + amount;
        System.out.println("Deposit successful.");
    }

    // Withdrawal method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}






