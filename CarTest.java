class Car {
    String brand, model;
    int year;

    Car(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }

    void start() {
        System.out.println("Car is starting...");
    }
}

public class CarTest {
    public static void main(String[] args) {
        Car c = new Car("Toyota", "Fortuner", 2024);
        c.start();
    }
}
