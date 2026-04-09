package com.example.travel_destination_planner.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="destinations")
public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String countryName;
    private String capital;
    private String currency;
    private String region;
    private String flagURL;
    private Long population;

    @OneToMany(mappedBy = "destination",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Wishlist> wishlist;

}
