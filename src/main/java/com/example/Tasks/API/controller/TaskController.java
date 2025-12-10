package com.example.Tasks.API.controller;

import com.example.Tasks.API.models.Task;
import com.example.Tasks.API.service.TaskService;
import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;
    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }
    @GetMapping
    //need to get all the tasks related to the user
    public ResponseEntity<List<Task>>getAllTasks(){
        List<Task> allTasks= taskService.getAllTasks();
        return ResponseEntity.status(HttpStatus.OK).body(allTasks);


    }

    @PostMapping

    public ResponseEntity<Task> createTask(@RequestBody Task task){
         Task taskResponse = taskService.createTask(task);
         return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable String taskId){
         Task  taskResponse =  taskService.getTaskById(taskId);
         return ResponseEntity.status(HttpStatus.OK).body(taskResponse);
    }
    @PutMapping("/{taskId}")

    public ResponseEntity<Task> udpdateTaskById(@PathVariable String taskId,@RequestBody Task task){
          Task updateTask = taskService.updateTaskById(taskId,task);
          return ResponseEntity.status(HttpStatus.ACCEPTED).body(updateTask);

    }
    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTaskById(@PathVariable String TaskId){
        String taskResponse = taskService.deleteTaskById(TaskId);
        return ResponseEntity.status(HttpStatus.OK).body(taskResponse);
    }
}
