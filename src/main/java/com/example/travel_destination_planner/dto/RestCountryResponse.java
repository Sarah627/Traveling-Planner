package com.example.travel_destination_planner.dto;

import lombok.*;
import java.util.List;
import java.util.Map;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RestCountryResponse {
    private NameDTO name;
    private List<String> capital;
    private String region;
    private Long population;
    private Map<String, CurrencyDetailsDTO> currencies;
    private FlagsDTO flags;
}
