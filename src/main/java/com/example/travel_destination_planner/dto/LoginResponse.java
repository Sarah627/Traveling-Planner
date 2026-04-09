package com.example.travel_destination_planner.dto;

import com.example.travel_destination_planner.models.Role;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String email;
    private String name;
    private int userId;
    private Role role;
}
