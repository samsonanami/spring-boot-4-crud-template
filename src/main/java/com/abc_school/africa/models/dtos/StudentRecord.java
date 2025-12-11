package com.abc_school.africa.models.dtos;

public record StudentRecord(
        Long id,
        String fullName,
        String email,
        boolean active
) {
}
