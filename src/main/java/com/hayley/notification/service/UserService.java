package com.hayley.notification.service;

import org.springframework.stereotype.Service;

import com.hayley.notification.entity.User;
import com.hayley.notification.repository.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(String name, String email){
        User newUser = new User();

        newUser.setName(name);
        newUser.setEmail(email);

        return userRepository.save(newUser);
    }
}
