class Product {
    String productName;
    int[] stockHistory;

    Product(String productName, int[] stockHistory) {
        this.productName = productName;
        this.stockHistory = stockHistory;
    }

    int lastMonthIncrease() {
        int n = stockHistory.length;
        return stockHistory[n - 1] - stockHistory[n - 2];
    }
}

public class InventoryManagement {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Laptop", new int[]{50, 55, 60, 70}),
            new Product("Mobile", new int[]{100, 105, 110, 120}),
            new Product("Tablet", new int[]{30, 32, 31, 40}),
            new Product("Headphones", new int[]{80, 85, 84, 83})
        };

        Product best = products[0];
        for (int i = 1; i < products.length; i++) {
            if (products[i].lastMonthIncrease() > best.lastMonthIncrease()) {
                best = products[i];
            }
        }

        System.out.println("Product with highest stock increase: " + best.productName);
        System.out.println("Increase: " + best.lastMonthIncrease());
    }
}
