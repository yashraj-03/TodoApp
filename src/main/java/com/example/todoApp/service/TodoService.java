package com.example.todoApp.service;

import com.example.todoApp.dto.TodoRequestDto;
import com.example.todoApp.dto.TodoResponseDto;
import com.example.todoApp.model.TodoModel;
import com.example.todoApp.model.UserModel;
import com.example.todoApp.repository.TodoRepository;
import com.example.todoApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {

    private final TodoRepository repository;
    private final UserRepository userRepository;

    public TodoService(TodoRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }


    public TodoResponseDto createTodo(TodoRequestDto dto, String email) {

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        TodoModel todo = new TodoModel();
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setCompleted(dto.isCompleted());
        todo.setUser(user);

        TodoModel saved = repository.save(todo);

        return mapToResponse(saved);
    }

    public List<TodoResponseDto> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    public TodoResponseDto getTodoById(String id) {

        TodoModel todo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        return mapToResponse(todo);
    }


    public TodoResponseDto updateTodo(String id, TodoRequestDto dto) {

        TodoModel existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setCompleted(dto.isCompleted());

        TodoModel updated = repository.save(existing);

        return mapToResponse(updated);
    }


    public void deleteTodo(String id) {

        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        repository.deleteById(id);
    }


    public List<TodoResponseDto> getUserTodos(String email) {

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return repository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    private TodoResponseDto mapToResponse(TodoModel model) {

        TodoResponseDto dto = new TodoResponseDto();
        dto.setId(model.getId());
        dto.setTitle(model.getTitle());
        dto.setDescription(model.getDescription());
        dto.setCompleted(model.isCompleted());

        return dto;
    }
}
