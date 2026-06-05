package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.Connection;
import com.example.LinkedIn.LinkedIn.entities.ConnectionRequest;
import com.example.LinkedIn.LinkedIn.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConnectionRepo extends JpaRepository<Connection, Long> {

}
