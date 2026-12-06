package cinema.domain.entity;
public record Reservation(int id,String username,int movieId,String title,int seat,double price,String status) {}