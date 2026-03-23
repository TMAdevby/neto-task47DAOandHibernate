
--  Создаём схему, если не существует (и в нижнем регистре!)
CREATE SCHEMA IF NOT EXISTS firstnetotasksql;

--  Таблица persons с составным ключом
CREATE TABLE IF NOT EXISTS firstnetotasksql.persons (
                                                        name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    age INTEGER NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    city_of_living VARCHAR(100),

    -- Составной первичный ключ
    PRIMARY KEY (name, surname, age)
    );

--  Индексы (опционально)
CREATE INDEX IF NOT EXISTS idx_persons_city
    ON firstnetotasksql.persons(city_of_living);