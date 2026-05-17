package com.testapi.testapi.dto;

public record StudentInput(
        String firstName,
        String lastName,
        String email,
        String phone,
        String dateOfBirth
) {
}
