package taskmanagement;

import org.junit.jupiter.api.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    private TaskManager taskManager;
    private static final String MAIN_FILE = "tasks.json";
    private static final String TEST_FILE = "tasktest.json";

    @BeforeEach
    void setup() {
        try {
            // Copy main tasks.json → tasktest.json
            Files.copy(new File(MAIN_FILE).toPath(),
                    new File(TEST_FILE).toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to copy tasks.json to tasktest.json", e);
        }

        // Use the copied file for tests
        taskManager = new TaskManager(TEST_FILE);
    }

    @Test
    void testAddTask() {
        Task task = new Task(100, "Finish report", "2025-09-10", false);
        taskManager.addTask(task);

        List<Task> tasks = taskManager.getTasks();
        assertTrue(tasks.stream().anyMatch(t -> t.getTaskId() == 100));
    }

    @Test
    void testUpdateTask() {
        taskManager.updateTask(36, "Re-check Files (Updated)", "2025-09-22");
        Task updated = taskManager.getTasks().stream()
                .filter(t -> t.getTaskId() == 36)
                .findFirst()
                .orElseThrow();

        assertEquals("Re-check Files (Updated)", updated.getDescription());
        assertEquals("2025-09-22", updated.getDueDate());
    }

    @Test
    void testDeleteTask() {
        taskManager.deleteTask(37);
        assertFalse(taskManager.getTasks().stream().anyMatch(t -> t.getTaskId() == 37));
    }

    @Test
    void testMarkCompleted() {
        taskManager.markTaskCompleted(36);
        Task task = taskManager.getTasks().stream()
                .filter(t -> t.getTaskId() == 36)
                .findFirst()
                .orElseThrow();

        assertTrue(task.isCompleted());
    }
}
