
// sebab nak guna array dalam ni
import java.util.ArrayList;

public class Movie {
    // Attributes
    private String movieID;
    private String title;
    private String genre;
    private int duration;

    // List to store all movies (guna static so that semua part of system using
    // senarai movie yg sama)
    private static ArrayList<Movie> movieList = new ArrayList<>();

    // Default Constructor
    public Movie() {
        movieID = "";
        title = "";
        genre = "";
        duration = 0;
    }

    // Constructor
    public Movie(String movieID, String title, String genre, int duration) {
        this.movieID = movieID;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    // Getter Methods
    public String getMovieID() {
        return movieID;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    // Setter Methods
    public void setMovieID(String movieID) {
        this.movieID = movieID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Display Movie Information
    public String displayMovie() {
        return "Movie ID: " + movieID +
                "\nTitle: " + title +
                "\nGenre: " + genre +
                "\nDuration: " + duration + " minutes";
    }

    // untuk add movie into movie list
    public void addMovie() {
        movieList.add(this); // tambah object semasa ke dalam senarai. 'this' untuk panggil balik object
                             // Movie
        System.out.println("Movie successfully added.");
    }

    // remove movie from the movie list
    public void removeMovie() {
        movieList.remove(this); // remove object movie semasa dari senarai.
        System.out.println("Movie successfully removed");
    }

    // return the list of movies
    public static ArrayList<Movie> getMovieList() {
        return movieList;
    }

}