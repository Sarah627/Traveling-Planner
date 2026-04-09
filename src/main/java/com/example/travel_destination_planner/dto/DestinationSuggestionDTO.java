package com.example.travel_destination_planner.dto;

import lombok.*;

@Getter
@Setter
public class DestinationSuggestionDTO {

    private String name;
    private String capital;
    private String region;
    private Long population;
    private String currency;
    private String flagURL;
}
