package com.example.travel_destination_planner.controllers;

import com.example.travel_destination_planner.models.Destination;
import com.example.travel_destination_planner.services.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/user/destination")

public class UserDestinationController {
    @Autowired
    private  DestinationService destinationService;

    @GetMapping
    public ResponseEntity<List<Destination>> getAllDestinations(){
        List<Destination> destinations= destinationService.getAllDestinations();
        return ResponseEntity.ok(destinations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Destination> getDestinationById(@PathVariable Integer id){

        Destination destination=destinationService.getDestinationById(id);
        return ResponseEntity.ok(destination);

    }


    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<Destination>> searchDestinations(@PathVariable String keyword){
        List<Destination> destinations = destinationService.searchDestinations(keyword);
        return ResponseEntity.ok(destinations);
    }
}
