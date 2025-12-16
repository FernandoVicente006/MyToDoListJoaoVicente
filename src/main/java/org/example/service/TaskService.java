package org.example.service;

import org.example.model.Task;
import org.example.repository.TaskRepository;

import java.time.LocalDate;
import java.util.List;

public class TaskService {
    private final TaskRepository repository;

    public TaskService() {
        this.repository = new TaskRepository();
    }

    public void addTask(String description, LocalDate dueDate, String priority) {
        Task task = new Task(description, dueDate, priority);
        repository.addTask(task);
    }

    public List<Task> listTasks() {
        return repository.getAllTasks();
    }

    public void removeTask(int index) {
        repository.removeTask(index);
    }

    public void markTaskCompleted(int index) {
        repository.markTaskAsCompleted(index);
    }
}
