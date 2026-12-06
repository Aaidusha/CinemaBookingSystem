package cinema.domain.entity;
public class Booking {
    private final int id;
    private final Customer customer;
    private final Ticket ticket;
    public Booking(int id, Customer customer, Ticket ticket) { this.id = id; this.customer = customer; this.ticket = ticket; }
    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Ticket getTicket() { return ticket; }
    public String getStatus() { return ticket.getStatus(); }
    public void markPaid() { ticket.markPaid(); }
    public void cancel() { ticket.cancel(); }
    @Override public String toString() { return "Бронь №" + id + " | " + ticket; }
}
