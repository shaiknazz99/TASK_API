package com.example.Tasks.API.service;

import com.example.Tasks.API.models.Task;
import com.example.Tasks.API.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class TaskService {

    private  final TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }
    public List<Task> getAllTasks() {
        List<Task> allTasks = taskRepository.findAll();
        return allTasks;
    }

    public Task createTask(Task task) {
        String title = task.getTitle();
        boolean existingTitle = taskRepository.existsByTitle(title);
        if(existingTitle)
            throw new IllegalArgumentException("Task with title already exists..");

        LocalDateTime localDateTime  = LocalDateTime.now();
        task.setDateCreated(localDateTime);
        return taskRepository.save(task);
    }

    public Task getTaskById(String taskId) {
        Optional<Task> existingTask = taskRepository.findById(taskId);
        if(!existingTask.isEmpty()) throw new IllegalArgumentException("task with given id is not present..");
        Task taskResponse = existingTask.get();
        return taskResponse;
    }

    public Task updateTaskById(String taskId, Task task) {
        Optional<Task>existingTask = taskRepository.findById(taskId);
        if(!existingTask.isEmpty()) throw  new IllegalArgumentException("task is not present");
        LocalDateTime localDateTime = LocalDateTime.now();
        task.setDateUpdated(localDateTime);
        return taskRepository.save(task);
    }

    public String deleteTaskById(String taskId) {
        Optional<Task> existingTask = taskRepository.findById(taskId);
        if(!existingTask.isEmpty()) throw new IllegalArgumentException("task with id is not found.");
        taskRepository.deleteById(taskId);
        return "Task deleted Successfully...";
    }
}
