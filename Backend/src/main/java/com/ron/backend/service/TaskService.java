package com.ron.backend.service;

import com.ron.backend.dto.requestDto;
import com.ron.backend.dto.responseDto;
import com.ron.backend.entity.Task_;
import com.ron.backend.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public void addTask(requestDto task) {
        Task_ tsk = new Task_();
        tsk.setTaskName(task.getTaskName());
        tsk.setTaskDescription(task.getTaskDescription());

        tsk.setCompleted(false);
        tsk.setCreatedAt(LocalDateTime.now());
        tsk.setCompletedAt(null);

        repo.save(tsk);
    }

    public responseDto getTask(int id) {
        Task_ task = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("task not found with this id!"));

        return new responseDto(
                task.getId(),
                task.getTaskName(),
                task.getTaskDescription(),
                task.getCreatedAt(),
                task.getCompletedAt(),
                task.getCompleted()
        );
    }

    public List<responseDto> getAllTasks() {
        List<Task_> list = repo.findAll();
        List<responseDto> result = new ArrayList<>();

        list.forEach(task -> {
            requestDto taskDto = new requestDto();
            taskDto.setTaskName(task.getTaskName());
            taskDto.setTaskDescription(task.getTaskDescription());

            result.add(new responseDto(
                    task.getId(),
                    task.getTaskName(),
                    task.getTaskDescription(),
                    task.getCreatedAt(),
                    task.getCompletedAt(),
                    task.getCompleted()
            ));
        });

        return result;
    }

    public void updateTask(int id, requestDto task) {
        Task_ tsk = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("task not found with this id!"));

        tsk.setTaskName(task.getTaskName());
        tsk.setTaskDescription(task.getTaskDescription());
        repo.save(tsk);
    }


    public void removeTask(int id) {
        Optional<Task_> tsk = repo.findById(id);
        if(tsk.isPresent()) {
            repo.deleteById(id);
        }
    }

    public Boolean toggleTask(int id) {
        Task_ tsk = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("task not found with this id!"));

        tsk.setCompleted(!tsk.getCompleted());
        return tsk.getCompleted();
    }
}