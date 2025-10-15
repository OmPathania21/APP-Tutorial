class Circle {
    double radius;

    Circle(double r) {
        radius = r;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class CircleTest {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        System.out.println("Area: " + c.calculateArea());
    }
}
