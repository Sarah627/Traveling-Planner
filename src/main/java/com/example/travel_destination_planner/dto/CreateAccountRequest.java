package com.example.travel_destination_planner.dto;

import com.example.travel_destination_planner.models.Role;
import lombok.*;

@Getter
@Setter
public class CreateAccountRequest {
    private String name;
    private String email;
    private String password;
    private Role role;

}
