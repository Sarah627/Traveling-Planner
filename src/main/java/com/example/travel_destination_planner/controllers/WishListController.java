package com.example.travel_destination_planner.controllers;


import com.example.travel_destination_planner.models.Wishlist;
import com.example.travel_destination_planner.services.WishListService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins="http://localhost:4200")
@AllArgsConstructor
@RestController
@RequestMapping("user/wishlist")
public class WishListController {

    private final WishListService wishlistService;



    @PostMapping("/{userId}/{destinationId}")
    public ResponseEntity<Wishlist> addToWishlist(@PathVariable Integer userId,
                                                  @PathVariable Integer destinationId) {
        Wishlist wishlist = wishlistService.addToWishlist(userId, destinationId);
        return new ResponseEntity<>(wishlist, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Wishlist>> getUserWishlist(@PathVariable Integer userId) {
        List<Wishlist> wishlist = wishlistService.getUserWishlist(userId);
        return ResponseEntity.ok(wishlist);
    }

    @DeleteMapping("/{userId}/{destinationId}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable Integer userId,
                                                   @PathVariable Integer destinationId) {
        wishlistService.removeFromWishlist(userId, destinationId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
