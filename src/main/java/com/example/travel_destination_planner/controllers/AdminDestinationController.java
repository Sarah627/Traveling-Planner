package com.example.travel_destination_planner.controllers;


import com.example.travel_destination_planner.dto.DestinationSuggestionDTO;
import com.example.travel_destination_planner.models.Destination;
import com.example.travel_destination_planner.services.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/admin/destination")
public class AdminDestinationController {
@Autowired
    private DestinationService destinationService;

    @GetMapping("/name/{countryName}")
    public ResponseEntity<List<DestinationSuggestionDTO>> getDestination(@PathVariable String countryName) {
        List<DestinationSuggestionDTO> destinations = destinationService.getDestinationSuggestions(countryName);

        if (destinations == null || destinations.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(destinations, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Destination> addDestination(@RequestBody DestinationSuggestionDTO dto){
        Destination newDestination= destinationService.addDestination(dto);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Integer id){
        destinationService.deleteDestination(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
