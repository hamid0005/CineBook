package models;

public class PremiumTicklet extends Ticket{
    public PremiumTicklet(int ticketId, MovieShow movieShow, Customer customer, int seatNumber) {
        super(ticketId, movieShow, customer, seatNumber);
    }

    @Override
    public double calculatePrice() {
        return 800.0;
    }
}
