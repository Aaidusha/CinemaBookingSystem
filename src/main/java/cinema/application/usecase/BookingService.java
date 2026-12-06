package cinema.application.usecase;

import cinema.domain.entity.*;
import cinema.domain.repository.*;

import java.util.*;

public class BookingService {
    private final BookingRepository repo;
    private final MovieService movies;
    private final PaymentStrategy payment;

    public BookingService(BookingRepository repo, MovieService movies, PaymentStrategy payment) {
        this.repo = repo;
        this.movies = movies;
        this.payment = payment;
    }

    public List<Reservation> list(String user) throws Exception {
        return repo.list(user);
    }

    public Set<Integer> occupied(int movie) throws Exception {
        return repo.occupied(movie);
    }

    public void reserve(String user, int movie, int seat) throws Exception {
        Movie m = movies.find(movie);
        if (m.getHall().findSeat(seat) == null || occupied(movie).contains(seat))
            throw new IllegalArgumentException("Место недоступно");
        repo.reserve(user, movie, seat);
    }

    public void cancel(String user, int id) throws Exception {
        repo.cancel(user, id);
    }

    public void pay(String user) throws Exception {
        double total = 0;
        for (Reservation b : list(user)) if (b.status().equals("RESERVED")) total += b.price();
        payment.validate(total);
        repo.pay(user);
    }
}