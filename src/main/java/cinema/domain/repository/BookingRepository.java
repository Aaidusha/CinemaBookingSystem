package cinema.domain.repository;

import cinema.domain.entity.*;

import java.util.*;

public interface BookingRepository {
    List<Reservation> list(String username) throws Exception;

    Set<Integer> occupied(int movie) throws Exception;

    void reserve(String user, int movie, int seat) throws Exception;

    void cancel(String user, int id) throws Exception;

    void pay(String user) throws Exception;
}