class Mobile {
    String brand;
    String model;
    double price;

    Mobile(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void showDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: ₹" + price);
        System.out.println("-----------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Mobile m1 = new Mobile("Apple", "iPhone 15", 79999);
        Mobile m2 = new Mobile("Samsung", "Galaxy S23", 69999);
        Mobile m3 = new Mobile("OnePlus", "11R", 39999);

        m1.showDetails();
        m2.showDetails();
        m3.showDetails();
    }
}
