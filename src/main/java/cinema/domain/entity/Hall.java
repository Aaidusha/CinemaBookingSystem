package cinema.domain.entity;
import java.util.ArrayList;
import java.util.List;

public class Hall {
    private String name;
    // Композиция: места создаются и хранятся внутри зала.
    private final List<Seat> seats = new ArrayList<>();
    public Hall(String name, int seatCount) {
        setName(name);
        if (seatCount <= 0) throw new IllegalArgumentException("Количество мест должно быть больше нуля.");
        for (int i = 1; i <= seatCount; i++) seats.add(new Seat(i));
    }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название зала не может быть пустым.");
        this.name = name;
    }
    public List<Seat> getSeats() { return new ArrayList<>(seats); }
    public Seat findSeat(int number) {
        for (Seat seat : seats) if (seat.getNumber() == number) return seat;
        return null;
    }
    public int getAvailableSeatsCount() {
        int count = 0;
        for (Seat seat : seats) if (seat.isAvailable()) count++;
        return count;
    }
    public void showSeats() { System.out.println("Зал: " + name); for (Seat seat : seats) System.out.println("  " + seat); }
}
