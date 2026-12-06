package by.gstu.project.model;

public class Screening {
    private Movie movie;
    private int hall;
    private String time;
    private double price;

    public Screening(Movie movie, int hall, String time, double price) {
        this.movie = movie;
        this.hall = hall;
        this.time = time;
        this.price = price;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getHall() {
        return hall;
    }

    public String getTime() {
        return time;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return movie.getTitle() + " | Зал " + hall + " | " + time + " | " + price + " руб.";
    }
}