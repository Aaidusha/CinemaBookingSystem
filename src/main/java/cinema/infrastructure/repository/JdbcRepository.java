package cinema.infrastructure.repository;

import cinema.domain.entity.*;
import cinema.domain.repository.*;
import cinema.infrastructure.datasource.*;

import java.sql.*;
import java.util.*;

public class JdbcRepository implements MovieRepository, BookingRepository, UserRepository {
    private final DatabaseConfig db;

    public JdbcRepository(DatabaseConfig db) {
        this.db = db;
    }

    private PreparedStatement stmt(Connection c, String sql, Object... args) throws SQLException {
        PreparedStatement p = c.prepareStatement(sql);
        for (int i = 0; i < args.length; i++) p.setObject(i + 1, args[i]);
        return p;
    }

    private void change(String sql, Object... args) throws Exception {
        try (Connection c = db.open(); PreparedStatement p = stmt(c, sql, args)) {
            if (p.executeUpdate() == 0) throw new IllegalArgumentException("Запись не найдена или действие недоступно");
        }
    }

    public List<Movie> list() throws Exception {
        List<Movie> out = new ArrayList<>();
        try (Connection c = db.open(); PreparedStatement p = stmt(c, "SELECT * FROM movies ORDER BY id"); ResultSet s = p.executeQuery()) {
            while (s.next())
                out.add(new Movie(s.getInt("id"), s.getString("title"), s.getDouble("price"), new Hall("Зал " + s.getInt("id"), s.getInt("seats"))));
        }
        return out;
    }

    public void save(int id, String title, double price, int seats) throws Exception {
        if (id == 0) change("INSERT INTO movies(title,price,seats) VALUES (?,?,?)", title, price, seats);
        else change("UPDATE movies SET title=?,price=?,seats=? WHERE id=? AND seats=?", title, price, seats, id, seats);
    }

    public void delete(int id) throws Exception {
        change("DELETE FROM movies WHERE id=?", id);
    }

    public void register(String user, String hash, String role) throws Exception {
        change("INSERT INTO users(username,password_hash,role) VALUES (?,?,?)", user, hash, role);
    }

    public String[] find(String user) throws Exception {
        try (Connection c = db.open(); PreparedStatement p = stmt(c, "SELECT password_hash,role FROM users WHERE username=?", user); ResultSet s = p.executeQuery()) {
            return s.next() ? new String[]{s.getString(1), s.getString(2)} : null;
        }
    }

    public List<Reservation> list(String user) throws Exception {
        List<Reservation> out = new ArrayList<>();
        try (Connection c = db.open(); PreparedStatement p = stmt(c, "SELECT b.*,m.title FROM bookings b JOIN movies m ON m.id=b.movie_id WHERE username=? ORDER BY b.id", user); ResultSet s = p.executeQuery()) {
            while (s.next())
                out.add(new Reservation(s.getInt("id"), user, s.getInt("movie_id"), s.getString("title"), s.getInt("seat"), s.getDouble("price"), s.getString("status")));
        }
        return out;
    }

    public Set<Integer> occupied(int movie) throws Exception {
        Set<Integer> out = new HashSet<>();
        try (Connection c = db.open(); PreparedStatement p = stmt(c, "SELECT seat FROM bookings WHERE movie_id=? AND status<>'CANCELLED'", movie); ResultSet s = p.executeQuery()) {
            while (s.next()) out.add(s.getInt(1));
        }
        return out;
    }

    public void reserve(String user, int movie, int seat) throws Exception {
        change("INSERT INTO bookings(username,movie_id,seat,price) SELECT ?,id,?,price FROM movies WHERE id=? AND ? BETWEEN 1 AND seats", user, seat, movie, seat);
    }

    public void cancel(String user, int id) throws Exception {
        change("UPDATE bookings SET status='CANCELLED' WHERE username=? AND id=? AND status='RESERVED'", user, id);
    }

    public void pay(String user) throws Exception {
        change("UPDATE bookings SET status='PAID' WHERE username=? AND status='RESERVED'", user);
    }
}