CREATE TABLE IF NOT EXISTS users(username text PRIMARY KEY,password_hash text NOT NULL,role text NOT NULL CHECK(role IN ('ADMIN','CUSTOMER')));
CREATE TABLE IF NOT EXISTS movies(id serial PRIMARY KEY,title text NOT NULL,price numeric(12,2) NOT NULL CHECK(price>0),seats integer NOT NULL CHECK(seats BETWEEN 1 AND 1000));
CREATE TABLE IF NOT EXISTS bookings(id serial PRIMARY KEY,username text NOT NULL REFERENCES users(username),movie_id integer NOT NULL REFERENCES movies(id),seat integer NOT NULL CHECK(seat>0),price numeric(12,2) NOT NULL CHECK(price>0),status text NOT NULL DEFAULT 'RESERVED' CHECK(status IN ('RESERVED','PAID','CANCELLED')));
CREATE UNIQUE INDEX IF NOT EXISTS unique_active_seat ON bookings(movie_id,seat) WHERE status<>'CANCELLED';
INSERT INTO movies(title,price,seats) SELECT v.* FROM (VALUES ('Interstellar',2000,25),('Inception',2200,20),('The Matrix',1800,30)) v(title,price,seats) WHERE NOT EXISTS(SELECT 1 FROM movies);
