package by.gstu.project.model;

public class Movie {
    private String title;
    private String genre;
    private int ageLimit;

    public Movie(String title, String genre, int ageLimit) {
        this.title = title;
        this.genre = genre;
        this.ageLimit = ageLimit;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    @Override
    public String toString() {
        return title + " (" + genre + ", " + ageLimit + "+)";
    }
}