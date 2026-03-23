INSERT INTO firstnetotasksql.persons
(name, surname, age, phone_number, city_of_living)
VALUES
    ('Alexey', 'Ivanov', 33, '+375291111111', 'Moscow'),
    ('Maria', 'Petrova', 25, '+375292222222', 'Moscow'),
    ('Sergey', 'Cherepok', 40, '+375293333333', 'Minsk'),
    ('Alexey', 'Nezlobin', 36, '+375294444444', 'Minsk')
    ON CONFLICT (name, surname, age) DO NOTHING;