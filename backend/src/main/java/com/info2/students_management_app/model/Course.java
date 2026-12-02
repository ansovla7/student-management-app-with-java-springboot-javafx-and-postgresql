package com.info2.students_management_app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")

public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Integer credits;

    //ajout du constructeur de la classe course

    public Course(Long id, String title, String description, Integer credits) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.credits = credits;
    }
    //this one is important cause JPA needs it to create object
    public Course() {

    }

    //ajout des getters de la classe

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getCredits() {
        return credits;
    }

    //ajout des setters de la classe

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }
}


