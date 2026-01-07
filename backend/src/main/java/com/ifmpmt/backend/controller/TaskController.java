package com.ifmpmt.backend.controller;

import com.ifmpmt.backend.dto.TaskDTO;
import com.ifmpmt.backend.model.Task;
import com.ifmpmt.backend.repository.ProjectRepository;
import com.ifmpmt.backend.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(
        TaskService taskService,
        ProjectRepository projectRepository
    ) {
        this.taskService = taskService;
    }

    // Create a task for a specific project
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskDTO dto) {
        Task created = taskService.createTask(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Retrieve tasks for a project with optional date range, pagination and sorting
    @GetMapping
    public ResponseEntity<?> getTasks(
        @RequestParam Long projectId,
        @RequestParam(required = false) String startDate,
        @RequestParam(required = false) String endDate,
        @RequestParam(defaultValue = "0") Integer page,
        @RequestParam(defaultValue = "10") Integer size,
        @RequestParam(defaultValue = "priority") String sortBy
    ) {
        LocalDate start = null;
        LocalDate end = null;
        try {
            if (startDate != null) start = LocalDate.parse(startDate);
            if (endDate != null) end = LocalDate.parse(endDate);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body("Invalid date format. Use ISO yyyy-MM-dd");
        }
        Page<Task> pageRes = taskService.getTasks(projectId, start, end, page, size, sortBy);
        return ResponseEntity.ok().body(pageRes);
    }

    // Update task status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(
        @PathVariable Long id,
        @RequestParam Task.Status status
    ) {
        Task task = taskService.updateStatus(id, status);
        return ResponseEntity.ok(task);
    }
}
