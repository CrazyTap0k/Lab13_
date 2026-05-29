package dao;

import model.Employee;
import java.util.List;

public interface EmployeeDAO {
    void addEmployee(Employee emp);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    void updateEmployee(Employee emp);
    void deleteEmployee(int id);
    List<Employee> searchEmployees(String field, String value);
}
