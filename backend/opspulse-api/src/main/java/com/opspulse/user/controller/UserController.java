
package com.opspulse.user.controller;

import com.opspulse.user.service.UserService;
import com.opspulse.user.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUserResponses() {
        return ResponseEntity.ok(userService.getAllUserResponses());
    }
}
