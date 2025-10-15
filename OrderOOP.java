class Order {
    private double price;

    public Order(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class OrderOOP {
    public static void main(String[] args) {
        Order[] orders = {
            new Order(500.0),
            new Order(999.99),
            new Order(1200.0),
            new Order(399.5)
        };

        double total = 0;
        for (Order o : orders) {
            total += o.getPrice();
        }

        System.out.printf("Total price of all orders today: %.2f\n", total);
    }
}
