package com.example.api_timeline.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Set;

@Getter
@Setter
@Entity
public class User {

    @Id
    private Long id;

    private String prenom;
    private String nom;

    @ManyToMany(mappedBy = "users")
    @JsonIgnoreProperties("classes")
    private Set<Post> posts;




}
