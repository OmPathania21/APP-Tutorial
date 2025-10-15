// Abstract Class
abstract class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;

    // Constructor
    BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Abstract method (must be implemented by child classes)
    abstract double calculateInterest();

    // Common method for all accounts
    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}

// Savings Account Class
class SavingsAccount extends BankAccount {
    double interestRate = 0.04; // 4%

    SavingsAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    double calculateInterest() {
        return balance * interestRate;
    }
}

// Current Account Class
class CurrentAccount extends BankAccount {
    double interestRate = 0.02; // 2%

    CurrentAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    double calculateInterest() {
        return balance * interestRate;
    }
}

// Loan Account Class
class LoanAccount extends BankAccount {
    double interestRate = 0.08; // 8%

    LoanAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    double calculateInterest() {
        return balance * interestRate;
    }
}

// Main Class
public class BankingSystem {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount("S001", "Alice", 10000);
        BankAccount acc2 = new CurrentAccount("C001", "Bob", 20000);
        BankAccount acc3 = new LoanAccount("L001", "Charlie", 50000);

        acc1.displayAccountDetails();
        System.out.println("Interest: " + acc1.calculateInterest());
        System.out.println();

        acc2.displayAccountDetails();
        System.out.println("Interest: " + acc2.calculateInterest());
        System.out.println();

        acc3.displayAccountDetails();
        System.out.println("Interest: " + acc3.calculateInterest());
    }
}
