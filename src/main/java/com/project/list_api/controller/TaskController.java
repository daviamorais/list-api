package com.project.list_api.controller;

import com.project.list_api.dto.TaskRequestDTO;
import com.project.list_api.dto.TaskResponseDTO;
import com.project.list_api.model.Task;
import com.project.list_api.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@RequestBody TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setCreatedAt(LocalDateTime.now());

        Task saved = service.save(task);

        TaskResponseDTO response = new TaskResponseDTO();
        response.setId(saved.getId());
        response.setTitle(saved.getTitle());
        response.setStatus(saved.getStatus());
        response.setCreatedAt(saved.getCreatedAt());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public List<TaskResponseDTO> getAll() {
        return service.findAll().stream().map(task -> {
            TaskResponseDTO dto = new TaskResponseDTO();
            dto.setId(task.getId());
            dto.setTitle(task.getTitle());
            dto.setStatus(task.getStatus());
            dto.setCreatedAt(task.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/status/{status}")
    public List<TaskResponseDTO> getByStatus(@PathVariable String status) {
        return service.findByStatus(status).stream().map(task -> {
            TaskResponseDTO dto = new TaskResponseDTO();
            dto.setId(task.getId());
            dto.setTitle(task.getTitle());
            dto.setStatus(task.getStatus());
            dto.setCreatedAt(task.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}