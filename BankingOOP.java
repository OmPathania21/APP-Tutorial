class Account {
    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

public class BankingOOP {
    public static void main(String[] args) {
        Account[] accounts = {
            new Account(1000.0),
            new Account(2500.5),
            new Account(3200.75),
            new Account(800.25)
        };

        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }

        System.out.printf("Total balance in all savings accounts: %.2f\n", total);
    }
}
