package com.smartforce.todolist.api.Service;

import com.smartforce.todolist.api.DTO.Request.CreateTaskDTO;
import com.smartforce.todolist.api.DTO.Request.DeleteToDoTask;
import com.smartforce.todolist.api.DTO.Response.TaskResponseDTO;
import com.smartforce.todolist.api.Exceptions.InvalidTaskException;
import com.smartforce.todolist.api.Model.ToDoTask;

import java.util.List;

public interface ToDoTaskService {

    ToDoTask addTask(ToDoTask toDoTask) throws InvalidTaskException;

    List<ToDoTask> getAllTasks();

    void deleteTask(String id);
}
