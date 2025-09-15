package com.project.list_api.service;

import com.project.list_api.model.Task;
import com.project.list_api.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task save(Task task) {
        return repository.save(task);
    }

    public List<Task> findAll() {
        return repository.findAll();
    }

    public List<Task> findByStatus(String status) {
        return repository.findByStatus(status);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
