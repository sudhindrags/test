package com.ifmpmt.backend.dto;

import com.ifmpmt.backend.model.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDTO {
    private Long id;
    private String name;
    private int priority;
    private LocalDate dueDate;
    private String assignee;
    private Task.Status status;
    private Long projectId;
}
