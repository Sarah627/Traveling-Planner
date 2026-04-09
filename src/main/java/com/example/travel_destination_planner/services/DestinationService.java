package com.example.travel_destination_planner.services;

import com.example.travel_destination_planner.dto.DestinationSuggestionDTO;
import com.example.travel_destination_planner.dto.RestCountryResponse;
import com.example.travel_destination_planner.models.Destination;

import com.example.travel_destination_planner.repositories.DestinationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


@Service
public class DestinationService {
    @Autowired
    private DestinationRepo destinationRepo;
    @Autowired
    private RestTemplate restTemplate;

    private final String API_URL="https://restcountries.com/v3.1/name/";




    public List<DestinationSuggestionDTO> getDestinationSuggestions(String countryName) {
        String url = API_URL + countryName + "?fields=name,capital,region,population,currencies,flags";

        RestCountryResponse[] response = restTemplate.getForObject(url, RestCountryResponse[].class);

        List<DestinationSuggestionDTO> suggestions = new ArrayList<>();

        if (response != null) {
            for (RestCountryResponse country : response) {
                DestinationSuggestionDTO dto = new DestinationSuggestionDTO();

                dto.setName(
                        country.getName() != null ? country.getName().getCommon() : null
                );

                dto.setCapital(
                        country.getCapital() != null && !country.getCapital().isEmpty()
                                ? country.getCapital().get(0)
                                : null
                );

                dto.setRegion(country.getRegion());
                dto.setPopulation(country.getPopulation());

                if (country.getCurrencies() != null && !country.getCurrencies().isEmpty()) {
                    String firstCurrency = country.getCurrencies().keySet().iterator().next();
                    dto.setCurrency(firstCurrency);
                }

                dto.setFlagURL(
                        country.getFlags() != null ? country.getFlags().getPng() : null
                );

                suggestions.add(dto);
            }
        }

        return suggestions;
    }
    public Destination addDestination(DestinationSuggestionDTO dto) {
        if (destinationRepo.existsByCountryNameIgnoreCase(dto.getName())) {
            throw new RuntimeException("Destination already exists");
        }

        Destination destination = new Destination();
        destination.setCountryName(dto.getName());
        destination.setCapital(dto.getCapital());
        destination.setRegion(dto.getRegion());
        destination.setPopulation(dto.getPopulation());
        destination.setCurrency(dto.getCurrency());
        destination.setFlagURL(dto.getFlagURL());

        return destinationRepo.save(destination);
    }

    public void deleteDestination(Integer id) {
        destinationRepo.deleteById(id);
    }


    public List<Destination> getAllDestinations() {
        return destinationRepo.findAll();
    }

    public Destination getDestinationById(Integer id) {
        return destinationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found"));
    }

    public List<Destination> searchDestinations(String keyword) {
        return destinationRepo.findByCountryNameContainingIgnoreCase(keyword);
    }
}
