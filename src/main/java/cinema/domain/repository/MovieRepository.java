package cinema.domain.repository;

import cinema.domain.entity.*;

import java.util.*;

public interface MovieRepository {
    List<Movie> list() throws Exception;

    void save(int id, String title, double price, int seats) throws Exception;

    void delete(int id) throws Exception;
}