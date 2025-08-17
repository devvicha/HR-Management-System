package com.smartforce.todolist.api.DTO.Request;

public class CreateTaskDTO {

    private String task;

    public CreateTaskDTO(String task) {
        this.task = task;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
}
