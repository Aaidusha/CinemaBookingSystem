package cinema.application.usecase;

import cinema.domain.entity.*;

public class UserFactory {
    public User create(String name, String hash, String role) {
        return role.equals("ADMIN") ? new Admin(name, hash) : new Customer(name, hash);
    }
}