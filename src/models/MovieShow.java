package models;

public class MovieShow {
    private int showId;
    private Movie movie;
    private String showTime;
    private String showDate;
    private int availableSeats;

    public MovieShow(int showId, Movie movie, String showTime, String showDate, int availableSeats) {
        this.showId = showId;
        this.movie = movie;
        this.showTime = showTime;
        this.showDate = showDate;
        this.availableSeats = availableSeats;
    }
    public int getShowId() {
        return showId;
    }
    public Movie getMovie() {
        return movie;
    }
    public String getShowTime() {
        return showTime;
    }
    public String getShowDate() {
        return showDate;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }
    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
