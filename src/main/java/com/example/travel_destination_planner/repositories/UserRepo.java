package com.example.travel_destination_planner.repositories;

import com.example.travel_destination_planner.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {
    Optional<User> findUserByEmail(String email);
}
