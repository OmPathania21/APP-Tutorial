public class BankingProcedural {
    public static void main(String[] args) {
        double[] balances = {1000.0, 2500.5, 3200.75, 800.25};
        double total = 0;

        for (double balance : balances) {
            total += balance;
        }

        System.out.printf("Total balance in all savings accounts: %.2f\n", total);
    }
}
