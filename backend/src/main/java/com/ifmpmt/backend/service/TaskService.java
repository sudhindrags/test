package com.ifmpmt.backend.service;

import com.ifmpmt.backend.dto.TaskDTO;
import com.ifmpmt.backend.model.Project;
import com.ifmpmt.backend.model.Task;
import com.ifmpmt.backend.repository.ProjectRepository;
import com.ifmpmt.backend.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final NotificationService notificationService;

    private final ConcurrentHashMap<Long, ReentrantLock> locks = new ConcurrentHashMap<>();

    public TaskService(
        TaskRepository taskRepository,
        ProjectRepository projectRepository,
        NotificationService notificationService
    ) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.notificationService = notificationService;
    }

    public Task createTask(TaskDTO dto) {
        Project p = projectRepository
            .findById(dto.getProjectId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Project not found"));
        Task t = new Task();
        t.setName(dto.getName());
        t.setPriority(dto.getPriority());
        t.setDueDate(dto.getDueDate());
        t.setAssignee(dto.getAssignee());
        t.setStatus(Task.Status.PENDING);
        t.setProject(p);
        Task saved = taskRepository.save(t);
        notificationService.sendTaskNotification(
            saved.getAssignee(),
            "New Task: " + saved.getName(),
            "You were assigned to task '" + saved.getName() + "'."
        );
        return saved;
    }

    public Page<Task> getTasks(
        Long projectId,
        LocalDate start,
        LocalDate end,
        Integer page,
        Integer size,
        String sortBy
    ) {
        Project p = projectRepository
            .findById(projectId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Project not found"));
        Sort sort = Sort.by("priority");
        if ("dueDate".equalsIgnoreCase(sortBy)) {
            sort = Sort.by("dueDate");
        } else if ("priority".equalsIgnoreCase(sortBy)) {
            sort = Sort.by("priority");
        }
        Pageable pageable = PageRequest.of(page, size, sort);
        if (start != null && end != null) {
            return taskRepository.findByProjectAndDueDateBetween(
                p, start, end, pageable
            );
        } else {
            return taskRepository.findByProject(p, pageable);
        }
    }

    // thread-safe status update
    @Transactional
    public Task updateStatus(Long taskId, Task.Status newStatus) {
        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        ReentrantLock lock = locks.computeIfAbsent(taskId, k -> new ReentrantLock());
        lock.lock();
        try {
            task.setStatus(newStatus);
            Task saved = taskRepository.save(task);
            notificationService.sendTaskNotification(
                saved.getAssignee(),
                "Task Updated: " + saved.getName(),
                "Status changed to " + saved.getStatus()
            );
            return saved;
        } finally {
            lock.unlock();
        }
    }
}
