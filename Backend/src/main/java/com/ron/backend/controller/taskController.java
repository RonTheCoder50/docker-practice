package com.ron.backend.controller;

import com.ron.backend.dto.requestDto;
import com.ron.backend.dto.responseDto;
import com.ron.backend.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class taskController {

    @Autowired
    private TaskService service;

    @PostMapping("/add")
    public String addTask(@RequestBody requestDto task){
        service.addTask(task);
        return "Task added successfully";
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<responseDto> getTask(@PathVariable int id) {
        return ResponseEntity.ok(service.getTask(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<responseDto>> getAllTasks() {
        return ResponseEntity.ok(service.getAllTasks());
    }

    @DeleteMapping("/remove/{id}")
    public String removeTask(@PathVariable int id) {
        service.removeTask(id);
        return "Task deleted successfully";
    }

    @PutMapping("/update/{id}")
    public String updateTask(@PathVariable int id, @RequestBody requestDto task) {
        service.updateTask(id, task);
        return "Task updated successfully";
    }
}
