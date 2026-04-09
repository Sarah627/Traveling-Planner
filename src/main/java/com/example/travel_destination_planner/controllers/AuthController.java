package com.example.travel_destination_planner.controllers;
import com.example.travel_destination_planner.dto.CreateAccountRequest;
import com.example.travel_destination_planner.dto.CreateAccountResponse;
import com.example.travel_destination_planner.dto.LoginRequest;
import com.example.travel_destination_planner.dto.LoginResponse;
import com.example.travel_destination_planner.models.User;
import com.example.travel_destination_planner.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/auth")
public class AuthController {

private final AuthService authService;

@Autowired
    public AuthController(AuthService authService){
    this.authService=authService;
}

@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
    User user = authService.userLogin(loginRequest.getEmail(),loginRequest.getPassword());

    if (user == null){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
    }

    return ResponseEntity.ok(new LoginResponse(user.getEmail(),user.getName(),  user.getId(), user.getRole()));
}

@PostMapping("/register")
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest createAccountRequest){
    User user= authService.createUser(createAccountRequest.getEmail(),
            createAccountRequest.getPassword(),
            createAccountRequest.getName(),createAccountRequest.getRole());

    return  ResponseEntity.ok(new CreateAccountResponse(user.getName(), user.getEmail(), user.getRole(), user.getId()));

}


}
