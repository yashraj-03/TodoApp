package com.example.todoApp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "TodoModel")
public class TodoModel {

    @Id
    private String id;

    private String title;

    private String description;

    private boolean completed;

    @DBRef
    private UserModel user;
}
