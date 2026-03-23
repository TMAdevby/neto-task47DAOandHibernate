package com.example.netotask47daoandhibernate.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "persons", schema = "firstnetotasksql")
public class Person {

    // Составной первичный ключ через @EmbeddedId
    @EmbeddedId
    private PersonId id;  // ← Одно поле, содержащее составной ключ

    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;


    public Person() {}

    public Person(PersonId id, String phoneNumber, String cityOfLiving) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.cityOfLiving = cityOfLiving;
    }

    public PersonId getId() { return id; }
    public void setId(PersonId id) { this.id = id; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getCityOfLiving() { return cityOfLiving; }
    public void setCityOfLiving(String cityOfLiving) { this.cityOfLiving = cityOfLiving; }
}
