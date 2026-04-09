package com.example.travel_destination_planner;


import com.example.travel_destination_planner.models.Role;
import com.example.travel_destination_planner.models.User;
import com.example.travel_destination_planner.repositories.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public void run(String... args) throws Exception {
    if(userRepo.count()==0){
        User newUser= new User();
        User newAdmin= new User();

        newUser.setEmail("sarahsameh@gmail.com");
        newUser.setName("Sarah AboBakkr");
        newUser.setPassword(passwordEncoder.encode("123456"));
        newUser.setRole(Role.USER);

        userRepo.save(newUser);


        newAdmin.setEmail("alihussien@gmail.com");
        newAdmin.setName("Ali Hussien");
        newAdmin.setPassword(passwordEncoder.encode("hello@123"));
        newAdmin.setRole(Role.ADMIN);

        userRepo.save(newAdmin);
    }
    }



}
