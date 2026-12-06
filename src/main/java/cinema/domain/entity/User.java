package cinema.domain.entity;
public abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        setUsername(username);
        setPassword(password);
    }
    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Логин не может быть пустым.");
        this.username = username;
    }
    public void setPassword(String password) {
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Пароль не может быть пустым.");
        this.password = password;
    }
    public boolean checkPassword(String password) { return this.password.equals(password); }
    public abstract String getRole();
}
