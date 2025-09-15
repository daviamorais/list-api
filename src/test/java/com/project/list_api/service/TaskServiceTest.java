package com.project.list_api.service;

import com.project.list_api.model.Task;
import com.project.list_api.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private final TaskRepository repository = Mockito.mock(TaskRepository.class);
    private final TaskService service = new TaskService(repository);

    @Test
    void shouldReturnAllTasks() {
        Task task1 = new Task();
        task1.setTitle("Task 1");
        task1.setStatus("PENDING");

        Task task2 = new Task();
        task2.setTitle("Task 2");
        task2.setStatus("COMPLETED");

        Mockito.when(repository.findAll()).thenReturn(Arrays.asList(task1, task2));

        List<Task> result = service.findAll();

        assertEquals(2, result.size());
        assertEquals("Task 1", result.get(0).getTitle());
        assertEquals("COMPLETED", result.get(1).getStatus());
    }
}