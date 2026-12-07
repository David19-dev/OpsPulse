package com.opspulse.user.dto;

public record RegisterResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String status
) {
}
