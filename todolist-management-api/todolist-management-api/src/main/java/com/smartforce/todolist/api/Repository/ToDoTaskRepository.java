package com.smartforce.todolist.api.Repository;

import com.smartforce.todolist.api.Model.ToDoTask;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ToDoTaskRepository extends MongoRepository<ToDoTask, String> {
}
