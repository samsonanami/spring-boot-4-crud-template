package com.abc_school.africa.models.dtos;

import java.util.List;

public record Todos(
        List<Todo> todos,
        Integer total,
        Integer skip,
        Integer limit
) {
}
