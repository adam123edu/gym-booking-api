INSERT INTO APP_USER (username, password, role) VALUES
    ('admin', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ADMIN');

INSERT INTO GYM_CLASS (id, name, instructor, description, day_of_the_week, start_time, duration_minutes, max_participants) VALUES
(1, 'Yoga', 'Viktor Shynul', 'Morning yoga for all levels', 'Monday', '09:00', 60, 15),
(2, 'CrossFit', 'Joel Grandell', 'High intensity CrossFit workout', 'Wednesday', '18:00', 45, 10),
(3, 'Evening Pilates', 'Liridon Nuha', 'Pilates session', 'Friday', '19:00', 50, 12);


INSERT INTO BOOKING (id, participant_name, email, booked_at, gym_class_id) VALUES
(1, 'Muhammad Ali', 'ali@example.com', CURRENT_TIMESTAMP, 1),
(2, 'Mike Tyson', 'tyson@example.com', CURRENT_TIMESTAMP,1),
(3, 'Floyd Mayweather', 'mayweather@example.com', CURRENT_TIMESTAMP,3),
(4, 'Manny Pacquiao', 'pacquiao@example.com', CURRENT_TIMESTAMP, 2),
(5, 'Evander Holyfield', 'holyfield@example.com', CURRENT_TIMESTAMP, 3),
(6, 'George Foreman', 'foreman@example.com', CURRENT_TIMESTAMP, 3);

ALTER TABLE GYM_CLASS ALTER COLUMN ID RESTART WITH 4;
ALTER TABLE BOOKING ALTER COLUMN ID RESTART WITH 7;