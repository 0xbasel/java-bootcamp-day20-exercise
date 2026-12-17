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

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @GetMapping("/get")
    public List<Task> getAllTasks() {
        return tasks;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        if (tasks.isEmpty()) {
            return new ApiResponse("Task list is empty");
        }

        if (index < 0 || index > tasks.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (tasks.size() - 1));
        }

        tasks.set(index, task);
        return new ApiResponse("Task updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index) {
        if (tasks.isEmpty()) {
            return new ApiResponse("Task list is empty");
        }

        if (index < 0 || index > tasks.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (tasks.size() - 1));
        }

        tasks.remove(index);
        return new ApiResponse("Task deleted successfully");
    }

    @PutMapping("/change-status/{index}/{status}")
    public ApiResponse changeStatus(@PathVariable int index, @PathVariable boolean status) {
        if (tasks.isEmpty()) {
            return new ApiResponse("Task list is empty");
        }

        if (index < 0 || index > tasks.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (tasks.size() - 1));
        }

        Task task = tasks.get(index);
        task.setStatus(status);
        return new ApiResponse("Task status changed successfully");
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
