package com.example.todo.repository;

import com.example.todo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // No code needed here!
    // Spring automatically gives us:
    // findAll(), findById(), save(), deleteById() for FREE
}
