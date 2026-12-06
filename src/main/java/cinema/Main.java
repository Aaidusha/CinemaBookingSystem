package cinema;

import cinema.application.usecase.*;
import cinema.infrastructure.datasource.*;
import cinema.infrastructure.repository.*;
import cinema.presentation.controller.*;
import cinema.presentation.ui.*;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var repo = new JdbcRepository(new DatabaseConfig());
        var auth = new AuthService(repo);
        if (args.length == 2 && args[0].equals("--admin")) {
            String p = System.getenv("ADMIN_PASSWORD");
            if (p == null) throw new IllegalArgumentException("Set ADMIN_PASSWORD");
            auth.register(args[1], p, "ADMIN");
            return;
        }
        var movies = new MovieService(repo);
        var controller = new CinemaController(auth, movies, new BookingService(repo, movies, new DemoPayment()));
        SwingUtilities.invokeLater(() -> new MainFrame(controller).setVisible(true));
    }
}