package ru.ssau.curswork.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.ssau.curswork.dto.UserDto;
import ru.ssau.curswork.entity.User;
import ru.ssau.curswork.repository.UserRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class CustomUserDetailsServiceIntegrationTest {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void registerUser_ShouldSaveUser() {
        UserDto dto = new UserDto();
        dto.setUsername("testuser");
        dto.setPassword("password");

        UserDto registered = userDetailsService.registerUser(dto);

        assertThat(registered.getId()).isNotNull();
        assertThat(registered.getUsername()).isEqualTo("testuser");

        User user = userRepository.findByUsername("testuser").orElse(null);
        assertThat(user).isNotNull();
    }

    @Test
    void registerUser_WithExistingUsername_ShouldThrowException() {
        UserDto dto = new UserDto();
        dto.setUsername("existing");
        dto.setPassword("pass");
        userDetailsService.registerUser(dto);

        UserDto duplicate = new UserDto();
        duplicate.setUsername("existing");
        duplicate.setPassword("pass2");

        assertThrows(RuntimeException.class, () -> userDetailsService.registerUser(duplicate));
    }
}