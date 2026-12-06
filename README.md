# Cinema Booking System
Java 17+, Swing, PostgreSQL, Maven.

## Запуск в IntelliJ IDEA
1. Создайте базу cinema_db в PostgreSQL (DataGrip: CREATE DATABASE cinema_db;). Подключитесь именно к ней и выполните schema.sql.
2. Откройте pom.xml как Maven project, дождитесь загрузки JDBC.
3. Run → Edit Configurations → Application → Main class cinema.Main. Environment variables: DB_URL=jdbc:postgresql://localhost:5432/cinema_db; DB_USER=postgres; DB_PASSWORD=ваш пароль.
4. Для создания администратора один раз задайте Program arguments: --admin admin и переменную ADMIN_PASSWORD (свой пароль от 8 символов). Запустите. Затем удалите аргументы и ADMIN_PASSWORD, запустите обычный GUI. Клиенты регистрируются через GUI.
5. Оплата демонстрационная. Удаление фильма с историей броней запрещено внешним ключом; при изменении фильма число мест фиксировано. Каждый фильм соответствует одному показу/залу.

## Архитектура
GUI MainFrame → CinemaController → AuthService / MovieService / BookingService → интерфейсы domain.repository ← JdbcRepository → DatabaseConfig → PostgreSQL. Domain не зависит от внешних слоев. Main связывает компоненты. Factory создает роль пользователя; Strategy задает способ проверки демо-оплаты. List хранит результаты, Map индексирует фильмы, Set хранит занятые места. Thread загружает афишу, SwingUtilities обновляет GUI в EDT. Остальные операции синхронные.

## Проверка вручную
Создать администратора, добавить фильм, изменить цену, удалить фильм без броней. Зарегистрировать клиента, забронировать место, повторить бронь (ошибка), отменить, забронировать снова, оплатить, попытаться отменить оплаченный билет (ошибка). Перезапустить и проверить сохранение. Проверить второй аккаунт и отсутствие доступа к чужим броням. Пароли хранятся как PBKDF2 с солью.

## GitHub
Создайте репозиторий, добавьте collaborator через Settings → Collaborators. В корне: git init; git add .; git commit -m "Cinema clean architecture"; git branch -M main; git remote add origin URL_ВАШЕГО_РЕПОЗИТОРИЯ; git push -u origin main. Не добавляйте реальные пароли. Проверьте доступ преподавателя. Каждый участник делает собственные изменения и коммиты.

Исходные сущности Movie, Hall, Seat, User, Admin, Customer, Ticket, Booking сохранены; активное хранение броней использует Reservation, а корзина вычисляется из RESERVED записей. Ticket и Booking оставлены как исходные модели, не используются JDBC-потоком. Консольный интерфейс заменен Swing.
