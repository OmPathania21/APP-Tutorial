class Movie {
    String title;
    int[] ratings;

    Movie(String title, int[] ratings) {
        this.title = title;
        this.ratings = ratings;
    }

    double averageRating() {
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.length;
    }
}

public class MovieRatings {
    public static void main(String[] args) {
        Movie[] movies = {
            new Movie("Inception", new int[]{5, 4, 5, 4, 5}),
            new Movie("Interstellar", new int[]{5, 5, 4, 5, 5}),
            new Movie("Dunkirk", new int[]{4, 4, 3, 4, 4}),
            new Movie("Tenet", new int[]{4, 5, 4, 5, 4})
        };

        Movie best = movies[0];
        for (int i = 1; i < movies.length; i++) {
            if (movies[i].averageRating() > best.averageRating()) {
                best = movies[i];
            }
        }

        System.out.println("Best Movie: " + best.title);
        System.out.println("Average Rating: " + best.averageRating());
    }
}
