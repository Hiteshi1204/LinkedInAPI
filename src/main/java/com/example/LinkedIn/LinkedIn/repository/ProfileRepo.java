package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface ProfileRepo extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUserId(Long userId);
}
