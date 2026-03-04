package com.raji.questionnaire.model;

import jakarta.persistence.*;

@Entity
public class ReferenceDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Column(length = 5000)
    private String content;

    // Constructors
    public ReferenceDocument() {}

    public ReferenceDocument(String fileName, String content) {
        this.fileName = fileName;
        this.content = content;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}