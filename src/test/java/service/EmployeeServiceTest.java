package service;

import dao.DBUtil;
import model.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {

    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
    }

    @AfterEach
    void cleanDatabase() {
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate("DELETE FROM employees WHERE name LIKE 'TEST_%'");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testAddEmployee() {
        Employee employee = new Employee("TEST_SERVICE_ADD", "Manager", 30000.0);

        service.addEmployee(employee);

        List<Employee> list = service.getAllEmployees();

        boolean found = list.stream()
                .anyMatch(e -> e.getName().equals("TEST_SERVICE_ADD"));

        assertTrue(found);
    }

    @Test
    void testGetAllEmployees() {
        List<Employee> list = service.getAllEmployees();

        assertNotNull(list);
    }

    @Test
    void testUpdateEmployee() {
        Employee employee = new Employee("TEST_SERVICE_OLD", "Manager", 30000.0);

        service.addEmployee(employee);

        Employee saved = service.getAllEmployees().stream()
                .filter(e -> e.getName().equals("TEST_SERVICE_OLD"))
                .findFirst()
                .orElse(null);

        assertNotNull(saved);

        saved.setName("TEST_SERVICE_UPDATED");
        saved.setPosition("Developer");
        saved.setSalary(40000.0);

        service.updateEmployee(saved);

        boolean updated = service.getAllEmployees().stream()
                .anyMatch(e -> e.getName().equals("TEST_SERVICE_UPDATED")
                        && e.getPosition().equals("Developer")
                        && e.getSalary() == 40000.0);

        assertTrue(updated);
    }

    @Test
    void testDeleteEmployee() {
        Employee employee = new Employee("TEST_SERVICE_DELETE", "Manager", 30000.0);

        service.addEmployee(employee);

        Employee saved = service.getAllEmployees().stream()
                .filter(e -> e.getName().equals("TEST_SERVICE_DELETE"))
                .findFirst()
                .orElse(null);

        assertNotNull(saved);

        service.deleteEmployee(saved.getId());

        boolean exists = service.getAllEmployees().stream()
                .anyMatch(e -> e.getId() == saved.getId());

        assertFalse(exists);
    }

    @Test
    void testAddNullEmployee() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addEmployee(null);
        });
    }

    @Test
    void testEmptyName() {
        Employee employee = new Employee("", "Manager", 30000.0);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addEmployee(employee);
        });
    }

    @Test
    void testNegativeSalary() {
        Employee employee = new Employee("TEST_BAD_SALARY", "Manager", -100.0);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addEmployee(employee);
        });
    }
}