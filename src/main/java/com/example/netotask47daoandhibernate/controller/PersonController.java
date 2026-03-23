package com.example.netotask47daoandhibernate.controller;

import com.example.netotask47daoandhibernate.entity.Person;
import com.example.netotask47daoandhibernate.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

    /**
     * GET /persons/by-city?city=Moscow
     * Возвращает всех людей из указанного города
     */
    @GetMapping("/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.getPersonsByCity(city);

        if (persons.isEmpty()) {
            return ResponseEntity.noContent().build();  // 204 No Content
        }

        return ResponseEntity.ok(persons);  // 200 OK + список людей
    }

    /**
     * GET /persons/all
     * Возвращает всех людей (для тестирования)
     */
    @GetMapping("/all")
    public ResponseEntity<List<Person>> getAllPersons() {
        return ResponseEntity.ok(personRepository.findAll());
    }
}
