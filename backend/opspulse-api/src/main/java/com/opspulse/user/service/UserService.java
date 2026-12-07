
package com.opspulse.user.service;

import com.opspulse.user.entity.User;
import com.opspulse.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.opspulse.user.dto.UserResponse;
import com.opspulse.user.dto.RegisterRequest;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository; // Inject UserRepository
    private final PasswordEncoder passwordEncoder; // Inject PasswordEncoder
    private final RoleService roleService; // Inject RoleService

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleService roleService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    public List<UserResponse> getAllUserResponses() {
        return userRepository.findAll().stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getStatus(),
                        user.getCreatedAt()
                ))
                .toList();
    }

    @Transactional 
    public UserResponse registerUser(RegisterRequest request) {
        
        // Normalize email to lowercase and trim whitespace
        String email = request.email().trim().toLowerCase();

        // Check if email already exists
        if(emailExists(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        // Hash the password
        String passwordHash = passwordEncoder.encode(request.password());

        // Create a new User entity
        User newUserRegistration = new User(
            request.firstName(),
            request.lastName(),
            email,
            passwordHash
        );

        // Assign default role to the new user
        newUserRegistration.addRole(roleService.getRoleByName("INVENTORY_CLERK").orElseThrow(() -> new IllegalStateException("Default role not found")));

        // Save the new user
        User savedUser = userRepository.save(newUserRegistration);

        return new UserResponse(
            savedUser.getId(),
            savedUser.getFirstName(),
            savedUser.getLastName(),
            savedUser.getEmail(),
            savedUser.getStatus(),
            savedUser.getCreatedAt()
        );
    }
}
