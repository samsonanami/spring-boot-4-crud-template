package com.abc_school.africa.controllers;

import com.abc_school.africa.models.dtos.Todos;
import com.abc_school.africa.services.ExternalWrapperService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final ExternalWrapperService externalWrapperService;

    public TodoController(ExternalWrapperService externalWrapperService) {
        this.externalWrapperService = externalWrapperService;
    }

    @GetMapping
    public Todos getTodoForStudents() {
        System.out.println("getAllTodos Version 1.0");
        return externalWrapperService.getAllTodos();
    }
}
