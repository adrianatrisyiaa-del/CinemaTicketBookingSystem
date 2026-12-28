public class Movie {
    // Attributes
    private String movieID;
    private String title;
    private String genre;
    private int duration;

    // Default Constructor
    public Movie() {
    }

    // Constructor
    public Movie(String movieID, String title, String genre, int duration) {
        this.movieID = movieID;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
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

    // Display Movie Information
    public String displayMovie() {
        return "Movie ID: " + movieID +
                "\nTitle: " + title +
                "\nGenre: " + genre +
                "\nDuration: " + duration + " minutes";
    }

    public void addMovie() {
        System.out.println("Movie successfully added.");
    }

    public void removeMovie() {
        System.out.println("Movie successfully removed");
    }

}