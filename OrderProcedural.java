public class OrderProcedural {
    public static void main(String[] args) {
        double[] orders = {500.0, 999.99, 1200.0, 399.5};
        double total = 0;

        for (double order : orders) {
            total += order;
        }

        System.out.printf("Total price of all orders today: %.2f\n", total);
    }
}

