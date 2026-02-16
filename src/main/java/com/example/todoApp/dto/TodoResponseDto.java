package com.example.todoApp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoResponseDto {

    private String id;
    private String title;
    private String description;
    private boolean completed;
}
