package com.examplesite.JPATesting.service;

import com.examplesite.JPATesting.exception.DataIntegrityViolationException;
import com.examplesite.JPATesting.model.User;
import com.examplesite.JPATesting.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User saveUser(User user){
        if(user == null || user.getName() == null){
            throw new DataIntegrityViolationException("User and name cannot be null");
        }
        try {
            return repository.save(user);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("Invalid user data: " + e.getMessage());
        }
    }
}
