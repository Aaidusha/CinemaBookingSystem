package cinema.application.usecase;

import cinema.domain.entity.*;
import cinema.domain.repository.*;

import java.util.*;

public class MovieService {
    private final MovieRepository repo;

    public MovieService(MovieRepository repo) {
        this.repo = repo;
    }

    public List<Movie> list() throws Exception {
        return repo.list();
    }

    public Movie find(int id) throws Exception {
        Map<Integer, Movie> index = new HashMap<>();
        for (Movie m : list()) index.put(m.getId(), m);
        Movie m = index.get(id);
        if (m == null) throw new IllegalArgumentException("Фильм не найден");
        return m;
    }

    public void save(int id, String title, double price, int seats) throws Exception {
        new Movie(id, title, price, new Hall("Зал", seats));
        if (!Double.isFinite(price) || seats > 1000) throw new IllegalArgumentException("Некорректные данные");
        repo.save(id, title, price, seats);
    }

    public void delete(int id) throws Exception {
        repo.delete(id);
    }
}