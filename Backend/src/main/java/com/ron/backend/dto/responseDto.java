package com.ron.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class responseDto {
    private int id;
    private String taskName;
    private String taskDescription;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private Boolean completed;
}
