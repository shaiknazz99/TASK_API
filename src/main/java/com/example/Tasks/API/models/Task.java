package com.example.Tasks.API.models;

import org.springframework.data.annotation.Id;
import org.springframework.scheduling.config.IntervalTask;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class Task {

    @Id //auto generated
    private String  taskId;
    @NotBlank(message = "title should not be blank")
    private String title;
    @NotBlank(message = "description cannot be blank")
    private String description;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;
    private boolean  status= false;
    @NotBlank(message = "priority must be from 1 to 3 where priority goes from  top to bottom")
    private Integer priority;


    public String getTaskId(){
        return taskId;
    }
    public  void setTitle(String title){
        this.title = title;
    }
    public  String getTitle(){
        return title;
    }
    public void  setDescription(String description){
        this.description = description;
    }
    public String getDescription(){
        return description;
    }
    public void setDateCreated(LocalDateTime dateCreated){
        this.dateCreated = dateCreated;
    }
    public LocalDateTime getDateCreated(){
        return dateCreated;
    }
    public void setDateUpdated(LocalDateTime dateUpdated){
        this.dateUpdated  = dateUpdated;
    }
    public LocalDateTime getDateUpdated(){
        return dateUpdated;
    }

    public void  setStatus(boolean status){
        this.status  = status;
    }
    public boolean getStatus(){
        return status;
    }
    public void setPriority(Integer priority){
        this.priority = priority;
    }
    public Integer getPriority(){
        return priority;
    }

}
