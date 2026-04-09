package com.example.travel_destination_planner.services;


import com.example.travel_destination_planner.models.Role;
import com.example.travel_destination_planner.models.User;
import com.example.travel_destination_planner.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(UserRepo userRepo, PasswordEncoder passwordEncoder){
        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
    }

    public User userLogin(String email, String password) {
        System.out.println("Trying login with email: " + email);

        var optionalUser = userRepo.findUserByEmail(email);
        System.out.println("User found? " + optionalUser.isPresent());

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            System.out.println("Stored password hash: " + user.getPassword());
            System.out.println("Password matches? " + passwordEncoder.matches(password, user.getPassword()));
        }

        return optionalUser
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .orElse(null);
    }


    public User createUser(String email, String password, String name, Role role){

        if(userRepo.findUserByEmail(email).isPresent()){
            throw
                    new RuntimeException("user already exists");
        }
        User newUser= new User();
        newUser.setEmail(email);
        newUser.setName(name);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole(role);

        return userRepo.save(newUser);


    }
}
