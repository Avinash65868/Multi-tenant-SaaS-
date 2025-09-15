package com.example.notesapp.service;

import com.example.notesapp.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final List<User> users = List.of(
            new User("admin@acme.test", "admin", "acme"),
            new User("user@acme.test", "member", "acme"),
            new User("admin@globex.test", "admin", "globex"),
            new User("user@globex.test", "member", "globex")
    );

    public Optional<User> findByEmail(String email) {
        return users.stream().filter(u -> u.getEmail().equals(email)).findFirst();
    }
}
