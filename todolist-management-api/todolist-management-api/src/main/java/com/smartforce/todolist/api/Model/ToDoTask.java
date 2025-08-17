package com.smartforce.todolist.api.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ToDoList")
public class ToDoTask {

    @Id
    private String id;
    private String task;

    public ToDoTask() {
    }

    public ToDoTask(String id, String task) {
        this.id = id;
        this.task = task;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
}
