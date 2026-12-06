package cinema.domain.entity;
public class Seat {
    private final int number;
    private boolean available = true;
    public Seat(int number) { this.number = number; }
    public int getNumber() { return number; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public void reserve() throws CustomException {
        if (!available) throw new CustomException("Место №" + number + " уже занято.");
        available = false;
    }
    public void release() { available = true; }
    @Override public String toString() { return "Место №" + number + " (" + (available ? "свободно" : "занято") + ")"; }
}
