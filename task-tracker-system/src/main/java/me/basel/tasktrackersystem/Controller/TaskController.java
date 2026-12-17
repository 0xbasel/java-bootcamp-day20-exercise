package me.basel.tasktrackersystem.Controller;

import me.basel.tasktrackersystem.Api.ApiResponse;
import me.basel.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public List<Task> getAllTasks() {
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable String id, @RequestBody Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                tasks.set(i, task);
                return new ApiResponse("Task updated successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable String id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                tasks.remove(i);
                return new ApiResponse("Task deleted successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @PutMapping("/change-status/{id}/{status}")
    public ApiResponse changeStatus(@PathVariable String id, @PathVariable boolean status) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setStatus(status);
                return new ApiResponse("Task status changed successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @GetMapping("/get/{title}")
    public Task getTaskByTitle(@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }

        return null;
    }
}
