class Book {
    String title, author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class LibraryBookList {
    static void printBooksByAuthor(Book[] books, String author) {
        System.out.println("Books by " + author + ":");
        for (Book b : books) {
            if (b.author.equalsIgnoreCase(author)) {
                System.out.println(b.title);
            }
        }
    }

    public static void main(String[] args) {
        Book[] books = {
            new Book("Wings of Fire", "APJ Abdul Kalam"),
            new Book("Ignited Minds", "APJ Abdul Kalam"),
            new Book("The Guide", "R.K. Narayan"),
            new Book("Malgudi Days", "R.K. Narayan"),
            new Book("Godan", "Munshi Premchand")
        };

        printBooksByAuthor(books, "R.K. Narayan");
    }
}
