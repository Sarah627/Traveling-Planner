package com.example.travel_destination_planner.repositories;

import com.example.travel_destination_planner.models.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface DestinationRepo extends JpaRepository<Destination,Integer>{
    List<Destination> findByCountryNameContainingIgnoreCase(String keyword);
    boolean existsByCountryNameIgnoreCase(String countryName);
}
