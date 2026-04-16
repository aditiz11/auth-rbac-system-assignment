package com.example.authrbac.controller;

import com.example.authrbac.entity.Task;
import com.example.authrbac.entity.User;
import com.example.authrbac.repository.TaskRepository;
import com.example.authrbac.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        return (User) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        task.setUser(getCurrentUser());
        return taskRepository.save(task);
    }

    @GetMapping
    public List<Task> getAll() {
        User user = getCurrentUser();

        if (user.getRole().name().equals("ADMIN")) {
            return taskRepository.findAll();
        }

        return taskRepository.findByUser(user);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task updated) {
        Task task = taskRepository.findById(id).orElseThrow();

        if (!task.getUser().getId().equals(getCurrentUser().getId())) {
            throw new RuntimeException("Unauthorized");
        }

        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());

        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        Task task = taskRepository.findById(id).orElseThrow();

        if (!task.getUser().getId().equals(getCurrentUser().getId())) {
            throw new RuntimeException("Unauthorized");
        }

        taskRepository.delete(task);
        return "Deleted";
    }
}