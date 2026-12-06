package cinema.domain.entity;
public class Movie {
    private final int id;
    private String title;
    private double price;
    private Hall hall;
    public Movie(int id, String title, double price, Hall hall) {
        this.id = id; setTitle(title); setPrice(price); setHall(hall);
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Название фильма не может быть пустым.");
        this.title = title;
    }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Цена должна быть больше нуля.");
        this.price = price;
    }
    public Hall getHall() { return hall; }
    public void setHall(Hall hall) {
        if (hall == null) throw new IllegalArgumentException("У фильма должен быть зал.");
        this.hall = hall;
    }
    @Override public String toString() {
        return id + ". " + title + " | Цена: " + price + " тг | " + hall.getName() + " | Свободных мест: " + hall.getAvailableSeatsCount();
    }
}
