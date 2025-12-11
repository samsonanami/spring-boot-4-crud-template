package com.abc_school.africa.models.dtos;

public record Todo(
        Long id,
        String todo,
        boolean completed,
        Integer userId
) {
}
