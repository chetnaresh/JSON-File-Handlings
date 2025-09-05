package taskmanagement;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class TaskManager {
    private final String fileName;
    private ObjectMapper mapper = new ObjectMapper();
    private List<Task> tasks;


    public TaskManager() {
        this("tasks.json");
    }


    public TaskManager(String fileName) {
        this.fileName = fileName;
        this.tasks = loadTasks();
    }

    private List<Task> loadTasks() {
        try {
            File file = new File(fileName);
            if (file.exists()) {
                return mapper.readValue(file, new TypeReference<List<Task>>() {});
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    private void saveTasks() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(fileName), tasks);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void addTask(Task task) {
        boolean exists = tasks.stream().anyMatch(t -> t.getTaskId() == task.getTaskId());
        if (exists) {
            System.out.println("Task ID already exists.");
        } else {
            tasks.add(task);
            saveTasks();
            System.out.println("Task added successfully!");
        }
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    public void updateTask(int id, String newDescription, String newDueDate) {
        for (Task task : tasks) {
            if (task.getTaskId() == id) {
                task.setDescription(newDescription);
                task.setDueDate(newDueDate);
                saveTasks();
                System.out.println("Task updated successfully!");
                return;
            }
        }
        System.out.println("Task not found!");
    }

    public void deleteTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getTaskId() == id);
        if (removed) {
            saveTasks();
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Task not found!");
        }
    }

    public void markTaskCompleted(int id) {
        for (Task task : tasks) {
            if (task.getTaskId() == id) {
                task.setCompleted(true);
                saveTasks();
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task not found!");
    }


    public List<Task> getTasks() {
        return tasks;
    }
}
