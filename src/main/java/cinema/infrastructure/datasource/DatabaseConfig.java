package cinema.infrastructure.datasource;

import java.sql.*;

public class DatabaseConfig {
    public Connection open() throws SQLException {
        return DriverManager.getConnection(System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/cinema_db"), System.getenv().getOrDefault("DB_USER", "postgres"), System.getenv().getOrDefault("DB_PASSWORD", ""));
    }
}