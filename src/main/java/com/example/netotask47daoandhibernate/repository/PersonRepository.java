package com.example.netotask47daoandhibernate.repository;

import com.example.netotask47daoandhibernate.entity.Person;
import com.example.netotask47daoandhibernate.entity.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // 1. Поиск по городу — @Query + Native SQL
    @Query(value = """
            SELECT name, surname, age, phone_number, city_of_living 
            FROM firstnetotasksql.persons 
            WHERE city_of_living = :city
            """, nativeQuery = true)
    List<Person> findByCityOfLiving(@Param("city") String city);

    // 2. Поиск по возрасту (меньше) + сортировка — @Query + Native SQL
    @Query(value = """
            SELECT name, surname, age, phone_number, city_of_living 
            FROM firstnetotasksql.persons 
            WHERE age < :age 
            ORDER BY age ASC
            """, nativeQuery = true)
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(@Param("age") Integer age);

    // 3. Поиск по имени и фамилии — @Query + Native SQL
    @Query(value = """
            SELECT name, surname, age, phone_number, city_of_living 
            FROM firstnetotasksql.persons 
            WHERE name = :name AND surname = :surname
            """, nativeQuery = true)
    Optional<Person> findByIdNameAndIdSurname(@Param("name") String name,
                                              @Param("surname") String surname);

    // Дополнительно: поиск по точному возрасту
    @Query(value = """
            SELECT name, surname, age, phone_number, city_of_living 
            FROM firstnetotasksql.persons 
            WHERE age = :age
            """, nativeQuery = true)
    List<Person> findByIdAge(@Param("age") Integer age);

    // Дополнительно: поиск по городу и возрасту
    @Query(value = """
            SELECT name, surname, age, phone_number, city_of_living 
            FROM firstnetotasksql.persons 
            WHERE city_of_living = :city AND age < :maxAge
            """, nativeQuery = true)
    List<Person> findByCityAndAgeLessThan(@Param("city") String city,
                                          @Param("maxAge") Integer maxAge);
}