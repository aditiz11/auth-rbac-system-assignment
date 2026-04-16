package com.example.authrbac.repository;

import com.example.authrbac.entity.Task;
import com.example.authrbac.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}