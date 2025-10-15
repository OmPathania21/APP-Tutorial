class Book {
    String title, author;
    double price;

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    double discountedPrice(double d) {
        return price - (price * d / 100);
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book b = new Book("The Alchemist", "Paulo Coelho", 499);
        System.out.println("Price after 10% discount: ₹" + b.discountedPrice(10));
    }
}
