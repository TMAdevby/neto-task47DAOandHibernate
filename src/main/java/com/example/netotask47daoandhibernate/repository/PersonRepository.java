package com.example.netotask47daoandhibernate.repository;

import com.example.netotask47daoandhibernate.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = true)
public class PersonRepository {

    // Правильная инъекция EntityManager
    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        // JPQL-запрос (работает с Entity, а не таблицами)
        String jpql = "SELECT p FROM Person p WHERE p.cityOfLiving = :city";

        TypedQuery<Person> query = entityManager.createQuery(jpql, Person.class);
        query.setParameter("city", city);

        return query.getResultList();
    }


   //  Сохранить нового человека

    @Transactional
    public Person save(Person person) {
        entityManager.persist(person);
        return person;
    }


     // Найти всех людей (для фильтрации в Java)

    public List<Person> findAll() {
        return entityManager.createQuery("SELECT p FROM Person p", Person.class)
                .getResultList();
    }
}
