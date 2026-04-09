package com.example.travel_destination_planner.dto;

import com.example.travel_destination_planner.models.Role;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountResponse {


    private String name;
    private String email;
    private Role role;
    private int user_id;

}
