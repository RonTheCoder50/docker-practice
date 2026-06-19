package com.ron.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Task_ {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    private String taskName;
    private String taskDescription;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private Boolean completed;
}
