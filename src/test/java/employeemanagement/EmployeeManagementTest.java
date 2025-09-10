package employeemanagement;

import org.junit.jupiter.api.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeManagementTest {

    private EmployeeManager manager;
    private static final String TEST_FILE = "employees1.json";

    @BeforeEach
    void setup() {
        manager = new EmployeeManager(TEST_FILE);

        // ✅ Clear existing employees before each test
        manager.getEmployees().clear();
        // removed saveEmployees() since it's private
    }

    @Test
    void testAddEmployee() {
        Address addr = new Address("MG Road", "Bangalore", "560001");
        List<Project> projects = List.of(new Project(1, "AI System", "Ongoing"));
        Employee emp = new Employee(201, "Aarav", "IT", addr, projects);

        manager.addEmployee(emp);

        List<Employee> employees = manager.getEmployees();
        assertEquals(1, employees.size());
        assertEquals("Aarav", employees.get(0).getName());
        assertEquals("IT", employees.get(0).getDepartment());
    }

    @Test
    void testUpdateEmployee() {
        Address addr = new Address("Whitefield", "Bangalore", "560048");
        List<Project> projects = List.of(new Project(2, "Finance Tracker", "Ongoing"));
        Employee emp = new Employee(202, "Meera", "Finance", addr, projects);
        manager.addEmployee(emp);

        Address newAddr = new Address("HSR Layout", "Bangalore", "560102");
        List<Project> newProjects = List.of(new Project(3, "Payroll System", "Completed"));

        manager.updateEmployee(202, "Meera Singh", "HR", newAddr, newProjects);
        Employee updated = manager.getEmployees().get(0);

        assertEquals("Meera Singh", updated.getName());
        assertEquals("HR", updated.getDepartment());
        assertEquals("HSR Layout", updated.getAddress().getStreet());
    }

    @Test
    void testDeleteEmployee() {
        Address addr = new Address("Koramangala", "Bangalore", "560034");
        Employee emp = new Employee(203, "Rohan", "Admin", addr, new ArrayList<>());
        manager.addEmployee(emp);

        manager.deleteEmployee(203);
        assertTrue(manager.getEmployees().isEmpty());
    }

    @Test
    void testSearchEmployee() {
        Address addr = new Address("Indiranagar", "Bangalore", "560038");
        Employee emp = new Employee(204, "Sneha", "Tech", addr, new ArrayList<>());
        manager.addEmployee(emp);

        Optional<Employee> found = manager.findEmployeeById(204);

        assertTrue(found.isPresent());
        assertEquals("Sneha", found.get().getName());
    }
}
