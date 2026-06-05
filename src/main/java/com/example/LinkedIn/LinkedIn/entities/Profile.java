package com.example.LinkedIn.LinkedIn.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "profiles")
@Getter
@Setter
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id",
            nullable = false)
    private User user;

    private String bio;

    private String Location;

    private String profilePicture;

    private int experience;

    private String education;

    private String skills;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
