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

    // 🔥 1. Поиск по городу — ЧЕРЕЗ @Query + JPQL
    @Query("SELECT p FROM Person p WHERE p.cityOfLiving = :city")
    List<Person> findByCityOfLiving(@Param("city") String city);

    // 🔥 2. Поиск по возрасту (меньше) + сортировка — УЖЕ БЫЛО @Query ✅
    @Query("SELECT p FROM Person p WHERE p.id.age < :age ORDER BY p.id.age ASC")
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(@Param("age") Integer age);

    // 🔥 3. Поиск по имени и фамилии — ЧЕРЕЗ @Query + JPQL
    @Query("SELECT p FROM Person p WHERE p.id.name = :name AND p.id.surname = :surname")
    Optional<Person> findByIdNameAndIdSurname(@Param("name") String name,
                                              @Param("surname") String surname);

    // 🔥 Дополнительно: поиск по точному возрасту (для примера)
    @Query("SELECT p FROM Person p WHERE p.id.age = :age")
    List<Person> findByIdAge(@Param("age") Integer age);

    // 🔥 Дополнительно: поиск по городу и возрасту
    @Query("SELECT p FROM Person p WHERE p.cityOfLiving = :city AND p.id.age < :maxAge")
    List<Person> findByCityAndAgeLessThan(@Param("city") String city,
                                          @Param("maxAge") Integer maxAge);
}