package com.opspulse.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.opspulse.user.dto.RegisterRequest;
import com.opspulse.user.dto.RegisterResponse;
import com.opspulse.user.dto.UserResponse;
import com.opspulse.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    /*
        the request body is a JSON object that contains the user's registration details, 
        such as first name, last name, email, and password. 
        The @Valid annotation ensures that the request body is validated against the constraints defined in the RegisterRequest class. 
        If the validation fails, Spring will automatically return a 400 Bad Request response with details about the validation errors.
    */
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@Valid @RequestBody RegisterRequest request) {
        // Call the UserService to register the user and get the UserResponse
        UserResponse userResponse = this.userService.registerUser(request);

        // Return a 201 Created response with the user's registration details
        return ResponseEntity.status(HttpStatus.CREATED).body(new RegisterResponse(
                userResponse.id(),
                userResponse.firstName(),
                userResponse.lastName(),
                userResponse.email(),
                userResponse.status()
        ));
    }
}