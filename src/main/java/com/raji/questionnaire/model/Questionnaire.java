package com.raji.questionnaire.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Questionnaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Question> questions;

    @OneToMany(cascade = CascadeType.ALL)
    private List<GeneratedAnswer> generatedAnswers;

    @ManyToOne
    private User user;

    // Constructors
    public Questionnaire() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }

    public List<GeneratedAnswer> getGeneratedAnswers() { return generatedAnswers; }
    public void setGeneratedAnswers(List<GeneratedAnswer> generatedAnswers) { this.generatedAnswers = generatedAnswers; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}