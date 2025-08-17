package com.smartforce.todolist.api.Controller;

import com.smartforce.todolist.api.DTO.Request.CreateTaskDTO;
import com.smartforce.todolist.api.DTO.Request.DeleteToDoTask;
import com.smartforce.todolist.api.DTO.Response.TaskResponseDTO;
import com.smartforce.todolist.api.Exceptions.InvalidTaskException;
import com.smartforce.todolist.api.Model.ToDoTask;
import com.smartforce.todolist.api.Service.ToDoTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/to-do-tasks")
@CrossOrigin("*")
public class ToDoTaskController {

    @Autowired
    private ToDoTaskService toDoTaskService;

    @PostMapping
    public ResponseEntity<ToDoTask> addTask(@RequestBody ToDoTask toDoTask) throws InvalidTaskException {
        return new ResponseEntity<>(toDoTaskService.addTask(toDoTask), HttpStatus.CREATED);
    }


    @GetMapping
    public List<ToDoTask> getAllTasks(){
        return toDoTaskService.getAllTasks();
    }

    @DeleteMapping
    public ResponseEntity<String> deleteTask(@RequestParam String id){
        toDoTaskService.deleteTask(id);
        return new ResponseEntity<>("To do task is deleted!", HttpStatus.OK);
    }

}
