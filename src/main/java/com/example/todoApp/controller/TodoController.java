package com.example.todoApp.controller;

import com.example.todoApp.dto.TodoRequestDto;
import com.example.todoApp.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.todoApp.dto.TodoResponseDto;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }


    @PostMapping
    public TodoResponseDto createTodo(
            @RequestBody TodoRequestDto dto
    ){
        return service.createTodo(dto, "test@gmail.com"); // temp user
    }



    @GetMapping
    public List<TodoResponseDto> getAllTodos() {
        return service.getAllTodos();
    }


    @GetMapping("/{id}")
    public TodoResponseDto getTodoById(
            @PathVariable String id
    ) {
        return service.getTodoById(id);
    }


    @PutMapping("/{id}")
    public TodoResponseDto updateTodo(
            @PathVariable String id,
            @Valid @RequestBody TodoRequestDto dto
    ) {
        return service.updateTodo(id, dto);
    }


    @DeleteMapping("/{id}")
    public String deleteTodo(
            @PathVariable String id
    ) {
        service.deleteTodo(id);
        return "Todo deleted successfully";
    }
}
