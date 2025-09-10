package employeemanagement;

import java.util.*;

public class EmployeeApp {
    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Street: ");
                    String street = scanner.nextLine();
                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();
                    System.out.print("Enter Zipcode: ");
                    String zipcode = scanner.nextLine();
                    Address address = new Address(street, city, zipcode);

                    System.out.print("How many projects? ");
                    int n = scanner.nextInt();
                    scanner.nextLine();

                    List<Project> projects = new ArrayList<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter Project ID: ");
                        int pid = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Project Name: ");
                        String pname = scanner.nextLine();
                        System.out.print("Enter Status: ");
                        String status = scanner.nextLine();
                        projects.add(new Project(pid, pname, status));
                    }

                    Employee emp = new Employee(id, name, dept, address, projects);
                    manager.addEmployee(emp);
                }
                case 2 -> manager.viewEmployees();
                case 3 -> {
                    System.out.print("Enter Employee ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter New Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter New Street: ");
                    String street = scanner.nextLine();
                    System.out.print("Enter New City: ");
                    String city = scanner.nextLine();
                    System.out.print("Enter New Zipcode: ");
                    String zipcode = scanner.nextLine();
                    Address address = new Address(street, city, zipcode);

                    System.out.print("How many projects? ");
                    int n = scanner.nextInt();
                    scanner.nextLine();
                    List<Project> projects = new ArrayList<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter Project ID: ");
                        int pid = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Project Name: ");
                        String pname = scanner.nextLine();
                        System.out.print("Enter Status: ");
                        String status = scanner.nextLine();
                        projects.add(new Project(pid, pname, status));
                    }

                    manager.updateEmployee(id, name, dept, address, projects);
                }
                case 4 -> {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = scanner.nextInt();
                    manager.deleteEmployee(id);
                }
                case 5 -> {
                    System.out.print("Enter Employee ID to search: ");
                    int id = scanner.nextInt();
                    manager.searchEmployee(id);
                }
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
