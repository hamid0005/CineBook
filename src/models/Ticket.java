package models;

public abstract class Ticket {
    private int ticketId;
    private MovieShow movieShow;
    private Customer customer;
    private int seatNumber;
    public Ticket(int ticketId, MovieShow movieShow, Customer customer, int seatNumber) {
        this.ticketId = ticketId;
        this.movieShow = movieShow;
        this.customer = customer;
        this.seatNumber = seatNumber;
    }
    public int getTicketId() {
        return ticketId;
    }
    public MovieShow getMovieShow() {
        return movieShow;
    }
    public Customer getCustomer() {
        return customer;
    }
    public int getSeatNumber() {
        return seatNumber;
    }
    public abstract double calculatePrice();
}