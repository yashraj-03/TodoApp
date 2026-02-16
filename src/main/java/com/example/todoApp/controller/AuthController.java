package com.example.todoApp.controller;

import com.example.todoApp.dto.LoginRequestDto;
import com.example.todoApp.dto.RegisterRequestDto;
import com.example.todoApp.dto.TokenResponseDto;
import com.example.todoApp.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service){
        this.service = service;
    }

    @PostMapping("/login")
    public TokenResponseDto login(
            @RequestBody LoginRequestDto dto
    ){
        return service.login(dto);
    }

    @PostMapping("/register")
    public TokenResponseDto register(
            @Valid @RequestBody RegisterRequestDto dto
    ){
        return service.register(dto);
    }
}
