package com.flight.repository.service;

import com.flight.repository.model.User;
import com.flight.repository.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(User user) { return userRepository.save(user); }
    public Optional<User> getById(Long id) { return userRepository.findById(id); }
}
