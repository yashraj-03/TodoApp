package com.example.todoApp.repository;

import com.example.todoApp.model.TodoModel;
import com.example.todoApp.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends MongoRepository<TodoModel, String> {
    List<TodoModel> findByUser(UserModel user);
}
