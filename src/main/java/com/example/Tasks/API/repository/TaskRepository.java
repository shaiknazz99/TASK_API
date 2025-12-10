package com.example.Tasks.API.repository;

import com.example.Tasks.API.models.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends MongoRepository<Task,String> {
     public boolean existsByTitle(String title);
}
