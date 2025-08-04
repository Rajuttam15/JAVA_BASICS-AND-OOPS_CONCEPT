public class Task1 {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(123456789, "John Doe", 1000); // Initialize account using constructor
        account1.displayAccount(); // Display initial account details
        account1.deposit(500); // Deposit some money
        account1.withdraw(200); // Withdraw some money
    }
}
class BankAccount {
    private int accountNumber;
    private int balance;
    private String accountHolderName;

    // Constructor to initialize attributes
    public BankAccount(int accountNumber, String accountHolderName, int initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    // Getter for balance
    public int getBalance() {
        return balance;
    }

    // Getter and Setter for accountHolderName
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    // Deposit method with validation
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount: " + amount);
        }
    }

    // Withdraw method with validation
    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Cannot withdraw " + amount);
        } else {
            System.out.println("Invalid withdraw amount: " + amount);
        }
    }

    // Method to display account details
    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}
