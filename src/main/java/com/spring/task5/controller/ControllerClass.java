package com.spring.task5.controller;

import com.spring.task5.Dto.TodoDTO;
import com.spring.task5.Model.Todo;
import com.spring.task5.jarepo.Todorepo;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/todo")
public class ControllerClass {

    private final Todorepo todorepo;

    public ControllerClass(Todorepo todorepo){
        this.todorepo=todorepo;
    }

    @GetMapping
    public List<Todo> getTodos() {
        return todorepo.findAll();
    }

    @PostMapping
    public Todo add(@Valid @RequestBody TodoDTO todoDTO) {
        Todo todo=new Todo();
        todo.setTask(todoDTO.getTask());
        return todorepo.save(todo);
    }

    @PutMapping("{id}")
    public Todo update(@PathVariable int id,@Valid @RequestBody TodoDTO updatedttodoDTO) {
        Optional <Todo> optionalTodo=todorepo.findById(id);
        if(optionalTodo.isPresent()){
            Todo todo=optionalTodo.get();
            todo.setTask(updatedttodoDTO.getTask());
            return todorepo.save(todo);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String dlt(@PathVariable int id) {
        todorepo.deleteById(id);
        return "deleted succesfully";
    }

}