package com.example.travel_destination_planner.repositories;

import com.example.travel_destination_planner.models.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WishListRepo extends JpaRepository<Wishlist,Integer> {
    List<Wishlist> findByUserId(Integer userId);

    boolean existsByUserIdAndDestinationId(Integer userId, Integer destinationId);

    void deleteByUserIdAndDestinationId(Integer userId, Integer destinationId);
}
