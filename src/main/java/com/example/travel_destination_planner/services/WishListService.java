package com.example.travel_destination_planner.services;


import com.example.travel_destination_planner.models.Destination;
import com.example.travel_destination_planner.models.User;
import com.example.travel_destination_planner.models.Wishlist;
import com.example.travel_destination_planner.repositories.DestinationRepo;
import com.example.travel_destination_planner.repositories.UserRepo;
import com.example.travel_destination_planner.repositories.WishListRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@AllArgsConstructor
@Service
public class WishListService {

    private final WishListRepo wishlistRepo;
    private final UserRepo userRepo;
    private final DestinationRepo destinationRepo;


    public Wishlist addToWishlist(Integer userId, Integer destinationId) {

        if (wishlistRepo.existsByUserIdAndDestinationId(userId, destinationId)) {
            throw new RuntimeException("Destination already exists in wishlist");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Destination destination = destinationRepo.findById(destinationId)
                .orElseThrow(() -> new RuntimeException("Destination not found"));

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setDestination(destination);

        return wishlistRepo.save(wishlist);
    }

    public List<Wishlist> getUserWishlist(Integer userId) {
        return wishlistRepo.findByUserId(userId);
    }

    public void removeFromWishlist(Integer userId, Integer destinationId) {
        wishlistRepo.deleteByUserIdAndDestinationId(userId, destinationId);
    }
}





