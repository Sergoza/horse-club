package ru.ssau.curswork.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import ru.ssau.curswork.dto.UserDto;
import ru.ssau.curswork.service.CustomUserDetailsService;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CustomUserDetailsService userDetailsService;

    public UserController(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto,
                                                UriComponentsBuilder uriBuilder) {
        try {
            UserDto registered = userDetailsService.registerUser(userDto);
            URI location = uriBuilder.path("/users/{id}").buildAndExpand(registered.getId()).toUri();
            return ResponseEntity.created(location).body(registered);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}