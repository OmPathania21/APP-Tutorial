class Movie {

    String title;
    String genre;
    double rating;

    Movie(String title, String genre, double rating) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
    }

    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Rating: " + rating + "/10");
    }
}

public class MovieTest {  
    public static void main(String[] args) {

        Movie myMovie = new Movie("Inception", "Science Fiction", 8.8);

        myMovie.displayDetails();
    }
}
