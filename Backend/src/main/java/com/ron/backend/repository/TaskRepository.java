package com.ron.backend.repository;

import com.ron.backend.entity.Task_;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task_,Integer> {

}
