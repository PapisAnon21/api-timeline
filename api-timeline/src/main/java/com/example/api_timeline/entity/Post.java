package com.example.api_timeline.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.util.Set;

@Getter
@Setter
@Entity
public class Post {

    @Id
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER, targetClass = String.class)
    @JoinTable(name = "commentaires", joinColumns = @JoinColumn(name = "postId"))
    private Set<String> commentaires;


    @ManyToMany
    @JoinTable(name = "like_user_post", joinColumns = @JoinColumn(name = "post_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
    @JsonIgnoreProperties("users")
    private Set<User> users;


}
