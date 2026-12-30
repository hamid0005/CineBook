package models;

public class StandardTicket extends Ticket {
    public StandardTicket(int ticketId, MovieShow movieShow, Customer customer, int seatNumber) {
        super(ticketId, movieShow, customer, seatNumber);
    }

    @Override
    public double calculatePrice() {
        return 500.0;
    }
}