package employeemanagement;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class EmployeeManager {
    private String fileName;
    private ObjectMapper mapper = new ObjectMapper();
    private List<Employee> employees;


    public EmployeeManager() {
        this("employees1.json");
    }


    public EmployeeManager(String fileName) {
        this.fileName = fileName;
        this.employees = loadEmployees();
    }

    private List<Employee> loadEmployees() {
        try {
            File file = new File(fileName);
            if (file.exists()) {
                return mapper.readValue(file, new TypeReference<List<Employee>>() {});
            } else {
                mapper.writeValue(file, new ArrayList<Employee>());
            }
        } catch (IOException e) {
            System.out.println("Error loading employees: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    private void saveEmployees() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(fileName), employees);
        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    public void addEmployee(Employee emp) {
        boolean exists = employees.stream().anyMatch(e -> e.getEmployeeId() == emp.getEmployeeId());
        if (exists) {
            System.out.println("Employee ID already exists.");
        } else {
            employees.add(emp);
            saveEmployees();
            System.out.println("Employee added successfully!");
        }
    }

    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            employees.forEach(System.out::println);
        }
    }

    public void updateEmployee(int id, String name, String dept, Address address, List<Project> projects) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId() == id) {
                emp.setName(name);
                emp.setDepartment(dept);
                emp.setAddress(address);
                emp.setProjects(projects);
                saveEmployees();
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    public void deleteEmployee(int id) {
        boolean removed = employees.removeIf(e -> e.getEmployeeId() == id);
        if (removed) {
            saveEmployees();
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void searchEmployee(int id) {
        employees.stream()
                .filter(e -> e.getEmployeeId() == id)
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Employee not found!")
                );
    }


    public List<Employee> getEmployees() {
        return employees;
    }

    public Optional<Employee> findEmployeeById(int id) {
        return employees.stream().filter(e -> e.getEmployeeId() == id).findFirst();
    }
}
