package models;

public class VIPTicket extends Ticket{
    public VIPTicket(int ticketId, MovieShow movieShow, Customer customer, int seatNumber) {
        super(ticketId, movieShow, customer, seatNumber);
    }

    @Override
    public double calculatePrice() {
        return 1200.0;
    }
}
