package cinema.domain.entity;
public class Ticket {
    private final int id;
    private final Customer customer;
    private final Movie movie;
    private final Seat seat;
    private String status = "RESERVED";
    public Ticket(int id, Customer customer, Movie movie, Seat seat) {
        this.id = id; this.customer = customer; this.movie = movie; this.seat = seat;
    }
    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Movie getMovie() { return movie; }
    public Seat getSeat() { return seat; }
    public String getStatus() { return status; }
    public void setStatus(String status) {
        if (!status.equals("RESERVED") && !status.equals("PAID") && !status.equals("CANCELLED")) throw new IllegalArgumentException("Неизвестный статус билета.");
        this.status = status;
    }
    public void markPaid() { if (status.equals("RESERVED")) status = "PAID"; }
    public void cancel() { if (status.equals("RESERVED")) { status = "CANCELLED"; seat.release(); } }
    @Override public String toString() {
        return "Билет №" + id + " | " + movie.getTitle() + " | " + movie.getHall().getName() + " | Место №" + seat.getNumber() + " | " + movie.getPrice() + " тг | Статус: " + status;
    }
}
