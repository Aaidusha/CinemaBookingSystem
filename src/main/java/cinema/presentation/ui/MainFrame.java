package cinema.presentation.ui;

import cinema.presentation.controller.*;
import cinema.domain.entity.*;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final CinemaController c;
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Фильм", "Цена, тг", "Мест"}, 0) {
        public boolean isCellEditable(int r, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final JLabel status = new JLabel("Гость");
    private final JPanel buttons = new JPanel(new GridLayout(0, 3, 6, 6));
    private boolean busy;

    interface Task {
        void run() throws Exception;
    }

    public MainFrame(CinemaController c) {
        super("Cinema Booking System");
        this.c = c;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 480);
        setLocationRelativeTo(null);
        add(new JScrollPane(table));
        add(buttons, BorderLayout.SOUTH);
        add(status, BorderLayout.NORTH);
        button("Вход", () -> {
            String[] a = credentials();
            if (a != null) {
                c.login(a[0], a[1]);
                status.setText(c.admin() ? "Администратор" : "Клиент");
            }
        });
        button("Регистрация", () -> {
            String[] a = credentials();
            if (a != null) c.register(a[0], a[1]);
        });
        button("Выход из аккаунта", () -> {
            c.logout();
            status.setText("Гость");
        });
        button("Обновить", this::refresh);
        button("Добавить фильм", () -> edit(0));
        button("Изменить фильм", () -> edit(selected()));
        button("Удалить фильм", () -> {
            if (JOptionPane.showConfirmDialog(this, "Удалить фильм?") == 0) {
                c.delete(selected());
                refresh();
            }
        });
        button("Места", () -> {
            int id = selected();
            JOptionPane.showMessageDialog(this, "Занятые места: " + c.occupied(id));
        });
        button("Бронировать", () -> {
            String s = JOptionPane.showInputDialog(this, "Номер места");
            if (s != null) c.reserve(selected(), Integer.parseInt(s));
        });
        button("Мои билеты / корзина", () -> {
            StringBuilder b = new StringBuilder();
            double total = 0;
            for (Reservation x : c.bookings()) {
                b.append(x.id() + " | " + x.title() + " | место " + x.seat() + " | " + x.price() + " | " + x.status() + "\n");
                if (x.status().equals("RESERVED")) total += x.price();
            }
            JOptionPane.showMessageDialog(this, b + "К оплате: " + total + " тг");
        });
        button("Отменить бронь", () -> {
            String s = JOptionPane.showInputDialog(this, "ID брони");
            if (s != null) c.cancel(Integer.parseInt(s));
        });
        button("Оплатить (демо)", () -> {
            c.pay();
            JOptionPane.showMessageDialog(this, "Демо-оплата выполнена");
        });
        refresh();
    }

    private void button(String title, Task t) {
        JButton b = new JButton(title);
        buttons.add(b);
        b.addActionListener(e -> {
            if (busy) return;
            try {
                t.run();
            } catch (Exception ex) {
                error(ex);
            }
        });
    }

    private void error(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    private int selected() {
        int row = table.getSelectedRow();
        if (row < 0) throw new IllegalArgumentException("Выберите фильм");
        return (Integer) model.getValueAt(row, 0);
    }

    private String[] credentials() {
        JTextField u = new JTextField();
        JPasswordField p = new JPasswordField();
        return JOptionPane.showConfirmDialog(this, new Object[]{"Логин", u, "Пароль", p}, "Аккаунт", JOptionPane.OK_CANCEL_OPTION) == 0 ? new String[]{u.getText(), new String(p.getPassword())} : null;
    }

    private void edit(int id) throws Exception {
        int row = table.getSelectedRow();
        JTextField t = new JTextField(id == 0 ? "" : model.getValueAt(row, 1).toString()), p = new JTextField(id == 0 ? "" : model.getValueAt(row, 2).toString()), s = new JTextField(id == 0 ? "" : model.getValueAt(row, 3).toString());
        s.setEditable(id == 0);
        if (JOptionPane.showConfirmDialog(this, new Object[]{"Название", t, "Цена", p, "Мест", s}, "Фильм", JOptionPane.OK_CANCEL_OPTION) == 0) {
            c.save(id, t.getText(), Double.parseDouble(p.getText()), Integer.parseInt(s.getText()));
            refresh();
        }
    }

    private void refresh() {
        busy = true;
        new Thread(() -> {
            try {
                var data = c.movies();
                SwingUtilities.invokeLater(() -> {
                    model.setRowCount(0);
                    for (Movie m : data)
                        model.addRow(new Object[]{m.getId(), m.getTitle(), m.getPrice(), m.getHall().getSeats().size()});
                    busy = false;
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    busy = false;
                    error(e);
                });
            }
        }, "movie-loader").start();
    }
}