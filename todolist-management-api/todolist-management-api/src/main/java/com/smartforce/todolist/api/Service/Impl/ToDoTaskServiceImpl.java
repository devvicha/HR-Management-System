package com.smartforce.todolist.api.Service.Impl;

import com.smartforce.todolist.api.DTO.Request.CreateTaskDTO;
import com.smartforce.todolist.api.DTO.Request.DeleteToDoTask;
import com.smartforce.todolist.api.DTO.Response.TaskResponseDTO;
import com.smartforce.todolist.api.Exceptions.InvalidTaskException;
import com.smartforce.todolist.api.Model.ToDoTask;
import com.smartforce.todolist.api.Repository.ToDoTaskRepository;
import com.smartforce.todolist.api.Service.ToDoTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ToDoTaskServiceImpl implements ToDoTaskService {

    @Autowired
    private ToDoTaskRepository toDoTaskRepository;

    @Override
    public ToDoTask addTask(ToDoTask toDoTask) throws InvalidTaskException {
        if (toDoTask == null || toDoTask.getTask().trim().isEmpty()) {
            throw new InvalidTaskException("Task description cannot be empty");
        }

        toDoTaskRepository.save(toDoTask);

        return toDoTask;
    }

    @Override
    public List<ToDoTask> getAllTasks() {
        return toDoTaskRepository.findAll();


    }

    @Override
    public void deleteTask(String id) {
        toDoTaskRepository.deleteById(id);
    }
}
