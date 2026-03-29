package com.example.netotask47daoandhibernate.controller;

import com.example.netotask47daoandhibernate.entity.Person;
import com.example.netotask47daoandhibernate.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

    // Получить всех
    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        return ResponseEntity.ok(personRepository.findAll());
    }

    // Поиск по городу
    @GetMapping("/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.findByCityOfLiving(city);
        return persons.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(persons);
    }

    // Поиск по возрасту (меньше)
    @GetMapping("/younger-than")
    public ResponseEntity<List<Person>> getPersonsYoungerThan(@RequestParam Integer age) {
        List<Person> persons = personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
        return persons.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(persons);
    }

    // Поиск по имени и фамилии
    @GetMapping("/by-name-surname")
    public ResponseEntity<Person> getPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {

        Optional<Person> person = personRepository.findByIdNameAndIdSurname(name, surname);
        return person.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}