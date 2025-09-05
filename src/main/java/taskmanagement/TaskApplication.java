package taskmanagement;

import java.util.Scanner;

public class TaskApplication {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Task Management System =====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Task ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = scanner.nextLine();
                    System.out.print("Enter Due Date: ");
                    String dueDate = scanner.nextLine();

                    Task task = new Task(id, desc, dueDate, false);
                    manager.addTask(task);
                }
                case 2 -> manager.viewTasks();
                case 3 -> {
                    System.out.print("Enter Task ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Description: ");
                    String desc = scanner.nextLine();
                    System.out.print("New Due Date: ");
                    String dueDate = scanner.nextLine();
                    manager.updateTask(id, desc, dueDate);
                }
                case 4 -> {
                    System.out.print("Enter Task ID to delete: ");
                    int id = scanner.nextInt();
                    manager.deleteTask(id);
                }
                case 5 -> {
                    System.out.print("Enter Task ID to mark completed: ");
                    int id = scanner.nextInt();
                    manager.markTaskCompleted(id);
                }
                case 6 -> {
                    System.out.println("Exiting");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
