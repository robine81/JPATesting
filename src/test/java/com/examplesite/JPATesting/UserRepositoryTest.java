package com.examplesite.JPATesting;

import com.examplesite.JPATesting.exception.DataIntegrityViolationException;
import com.examplesite.JPATesting.model.User;
import com.examplesite.JPATesting.repository.UserRepository;
import com.examplesite.JPATesting.service.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ActiveProfiles("test")
@Import(UserService.class)
@DataJpaTest
class UserRepositoryTest {
    @Autowired
    private UserRepository repo;
    @Autowired
    private UserService service;
    private User savedUser1;
    private User savedUser2;
    private User savedUser3;

    @BeforeEach
    void setUp(){
        // arrange
        User user1 = new User();
        user1.setName("Anna");
        user1.setGender("female");

        User user2 = new User();
        user2.setName("Bosse");
        user2.setGender("male");

        User user3 = new User();
        user3.setName("Anna");
        user3.setGender("female");

        //act
        savedUser1 = repo.save(user1);
        savedUser2 = repo.save(user2);
        savedUser3 = repo.save(user3);
    }

    @AfterEach
    void tearDown(){
        repo = null;
        savedUser1 = null;
    }

    @Test
    @DisplayName("Sparar ett nytt objekt i databasen")
    void saveUserInDatabase(){
        //assert
        assertThat(repo.findAll()).hasSize(3);
    }

    @Test
    @DisplayName("Hämta ett objekt från databasen med findById")
    void testGetUserFromDatabase() {
        // act
        Optional<User> result = repo.findById(savedUser1.getId());

        // assert
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Anna");
        assertThat(result.get().getGender()).isEqualTo("female");
    }

    @Test
    @DisplayName("Hitta användare med ett specifikt namn")
    void testFindUserByName(){
        //act
        List<User> result = repo.findByName("Anna");

        //assert
        assertThat(result).hasSize(2);
        assertThat(result).allMatch(u -> u.getName().equals("Anna"));
    }

    @Test
    @DisplayName("Kasta exception vid null name")
    void testThrowExceptionWhenUserNull(){
        //arrange
        User user = new User();
        user.setName(null);
        user.setGender("female");

        //act & assert
        assertThrows(DataIntegrityViolationException.class, () ->
        {
            User result = service.saveUser(user);
        });
    }
}
