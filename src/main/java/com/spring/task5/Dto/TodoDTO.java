package com.spring.task5.Dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TodoDTO {
    @NotNull(message = "cannot be null")
    @Size(min = 5,message = "task must be atleast 5 characters")
    @NotBlank(message = "cannot be blank")
    private String task;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public TodoDTO(String task) {
        this.task = task;
    }

    public TodoDTO() {
    }

}
