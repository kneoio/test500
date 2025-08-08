package com.example.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "candidates")
public class Candidate extends PanacheEntity {
    
    @Column(nullable = false)
    public String firstName;
    
    @Column(nullable = false)
    public String lastName;
    
    @Column(nullable = false, unique = true)
    public String email;
    
    @Column
    public String phone;
    
    @Column(length = 1000)
    public String bio;
    
    @Column
    public Integer yearsOfExperience;
    
    @ElementCollection
    @CollectionTable(name = "candidate_skills", joinColumns = @JoinColumn(name = "candidate_id"))
    @Column(name = "skill")
    public List<String> skills;
    
    // Default constructor
    public Candidate() {}
    
    // Constructor
    public Candidate(String firstName, String lastName, String email, String phone, 
                    String bio, Integer yearsOfExperience, List<String> skills) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.bio = bio;
        this.yearsOfExperience = yearsOfExperience;
        this.skills = skills;
    }
    
    public static List<Candidate> findBySkill(String skill) {
        return find("SELECT c FROM Candidate c JOIN c.skills s WHERE s = ?1", skill).list();
    }
    
    public static List<Candidate> findByExperienceGreaterThan(Integer years) {
        return find("yearsOfExperience > ?1", years).list();
    }
}
