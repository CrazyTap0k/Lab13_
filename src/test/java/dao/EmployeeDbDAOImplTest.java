package dao;

import model.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeDbDAOImplTest {

    private EmployeeDbDAOImpl dao;

    @BeforeEach
    void setUp() {
        dao = new EmployeeDbDAOImpl();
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
        Employee employee = new Employee("TEST_DAO_ADD", "Manager", 30000.0);

        dao.addEmployee(employee);

        List<Employee> list = dao.getAllEmployees();

        boolean found = list.stream()
                .anyMatch(e -> e.getName().equals("TEST_DAO_ADD"));

        assertTrue(found);
    }

    @Test
    void testGetAllEmployees() {
        List<Employee> list = dao.getAllEmployees();

        assertNotNull(list);
    }

    @Test
    void testUpdateEmployee() {
        Employee employee = new Employee("TEST_DAO_OLD", "Manager", 30000.0);

        dao.addEmployee(employee);

        Employee saved = dao.getAllEmployees().stream()
                .filter(e -> e.getName().equals("TEST_DAO_OLD"))
                .findFirst()
                .orElse(null);

        assertNotNull(saved);

        saved.setName("TEST_DAO_UPDATED");
        saved.setPosition("Developer");
        saved.setSalary(40000.0);

        dao.updateEmployee(saved);

        boolean updated = dao.getAllEmployees().stream()
                .anyMatch(e -> e.getName().equals("TEST_DAO_UPDATED")
                        && e.getPosition().equals("Developer")
                        && e.getSalary() == 40000.0);

        assertTrue(updated);
    }

    @Test
    void testDeleteEmployee() {
        Employee employee = new Employee("TEST_DAO_DELETE", "Manager", 30000.0);

        dao.addEmployee(employee);

        Employee saved = dao.getAllEmployees().stream()
                .filter(e -> e.getName().equals("TEST_DAO_DELETE"))
                .findFirst()
                .orElse(null);

        assertNotNull(saved);

        dao.deleteEmployee(saved.getId());

        boolean exists = dao.getAllEmployees().stream()
                .anyMatch(e -> e.getId() == saved.getId());

        assertFalse(exists);
    }
}