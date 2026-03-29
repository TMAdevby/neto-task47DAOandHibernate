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

    // Поиск по городу
    List<Person> findByCityOfLiving(String city);

    // Поиск по возрасту (меньше) + сортировка по возрастанию
    @Query("SELECT p FROM Person p WHERE p.id.age < :age ORDER BY p.id.age ASC")
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(@Param("age") Integer age);

    // Поиск по имени и фамилии (возвращает Optional)
    Optional<Person> findByIdNameAndIdSurname(String name, String surname);
}