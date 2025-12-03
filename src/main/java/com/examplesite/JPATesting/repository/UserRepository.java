package com.examplesite.JPATesting.repository;

import com.examplesite.JPATesting.exception.DataIntegrityViolationException;
import com.examplesite.JPATesting.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByName(String name);
}
