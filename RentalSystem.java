class Vehicle {
    int speed, fuelCapacity;

    Vehicle(int speed, int fuelCapacity) {
        this.speed = speed;
        this.fuelCapacity = fuelCapacity;
    }

    void start() {
        System.out.println("Vehicle started...");
    }
}

class Car extends Vehicle {
    Car(int speed, int fuelCapacity) {
        super(speed, fuelCapacity);
    }
    void show() {
        System.out.println("Car -> Speed: " + speed + ", Fuel: " + fuelCapacity);
    }
}

class Bike extends Vehicle {
    Bike(int speed, int fuelCapacity) {
        super(speed, fuelCapacity);
    }
    void show() {
        System.out.println("Bike -> Speed: " + speed + ", Fuel: " + fuelCapacity);
    }
}

public class RentalSystem {
    public static void main(String[] args) {
        Car c = new Car(120, 50);
        Bike b = new Bike(80, 15);

        c.start();
        c.show();

        b.start();
        b.show();
    }
}
