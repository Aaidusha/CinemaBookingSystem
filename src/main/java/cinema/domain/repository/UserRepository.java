package cinema.domain.repository;

public interface UserRepository {
    void register(String user, String hash, String role) throws Exception;

    String[] find(String user) throws Exception;
}