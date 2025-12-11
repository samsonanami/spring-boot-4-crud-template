package com.abc_school.africa.services;

import com.abc_school.africa.models.dtos.Todos;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange(url = "https://dummyjson.com/todos")
public interface ExternalWrapperService {

    @GetExchange
    Todos getAllTodos();

}
