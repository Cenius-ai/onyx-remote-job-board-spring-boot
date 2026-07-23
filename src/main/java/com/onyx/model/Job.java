package com.onyx.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 150)
    private String company;

    @Column(nullable = false, length = 200)
    private String location;

    @Lob
    @Column(nullable = false, columnDefinition = "CLOB")
    private String description;

    @Column(nullable = false, length = 500)
    private String skills;

    @Column(nullable = false)
    private LocalDate datePosted;

    @Column(nullable = false)
    private boolean remote = true;

    public Job() {}

    public Job(String title, String company, String location, String description,
               String skills, LocalDate datePosted, boolean remote) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.description = description;
        this.skills = skills;
        this.datePosted = datePosted;
        this.remote = remote;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public LocalDate getDatePosted() { return datePosted; }
    public void setDatePosted(LocalDate datePosted) { this.datePosted = datePosted; }

    public boolean isRemote() { return remote; }
    public void setRemote(boolean remote) { this.remote = remote; }
}
