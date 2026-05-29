package service;

import dao.EmployeeDAO;
import dao.EmployeeDbDAOImpl;
import model.Employee;

import java.util.List;

public class EmployeeService {

    private final EmployeeDAO dao = new EmployeeDbDAOImpl();

    public void addEmployee(Employee employee) {
        checkEmployee(employee);
        dao.addEmployee(employee);
    }

    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    public Employee getEmployeeById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive");
        }

        return dao.getEmployeeById(id);
    }

    public void updateEmployee(Employee employee) {
        checkEmployee(employee);
        dao.updateEmployee(employee);
    }

    public void deleteEmployee(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive");
        }

        dao.deleteEmployee(id);
    }

    public List<Employee> searchEmployees(String field, String value) {
        return dao.searchEmployees(field, value);
    }

    private void checkEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (employee.getName() == null || employee.getName().isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (employee.getPosition() == null || employee.getPosition().isBlank()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }

        if (employee.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
    }
}