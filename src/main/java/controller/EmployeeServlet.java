package controller;

import model.Employee;
import service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    private EmployeeService service;

    @Override
    public void init() throws ServletException {
        service = new EmployeeService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteEmployee(request, response);
                break;
            default:
                listEmployees(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("insert".equals(action)) {
            insertEmployee(request, response);
        } else if ("update".equals(action)) {
            updateEmployee(request, response);
        } else {
            response.sendRedirect("employees");
        }
    }

    private void listEmployees(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String field = request.getParameter("field");
        String value = request.getParameter("value");

        List<Employee> list;

        if (value != null && !value.trim().isEmpty()) {
            list = service.searchEmployees(field, value);
        } else {
            list = service.getAllEmployees();
        }

        request.setAttribute("list", list);
        request.setAttribute("field", field);
        request.setAttribute("value", value);
        request.getRequestDispatcher("employee-list.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("employee-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Employee emp = service.getEmployeeById(id);

        request.setAttribute("emp", emp);
        request.getRequestDispatcher("employee-form.jsp").forward(request, response);
    }

    private void insertEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Employee emp = readEmployee(request, 0);

        if (emp == null) {
            request.setAttribute("error", "Заповніть усі поля правильно. Зарплата повинна бути більше 0.");
            request.getRequestDispatcher("employee-form.jsp").forward(request, response);
            return;
        }

        service.addEmployee(emp);
        response.sendRedirect("employees");
    }

    private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Employee emp = readEmployee(request, id);

        if (emp == null) {
            request.setAttribute("error", "Заповніть усі поля правильно. Зарплата повинна бути більше 0.");
            request.setAttribute("emp", service.getEmployeeById(id));
            request.getRequestDispatcher("employee-form.jsp").forward(request, response);
            return;
        }

        service.updateEmployee(emp);
        response.sendRedirect("employees");
    }

    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        service.deleteEmployee(id);
        response.sendRedirect("employees");
    }

    private Employee readEmployee(HttpServletRequest request, int id) {
        String name = request.getParameter("name");
        String position = request.getParameter("position");
        String salaryText = request.getParameter("salary");

        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        if (position == null || position.trim().isEmpty()) {
            return null;
        }

        try {
            double salary = Double.parseDouble(salaryText);

            if (salary <= 0) {
                return null;
            }

            if (id == 0) {
                return new Employee(name, position, salary);
            }

            return new Employee(id, name, position, salary);

        } catch (Exception e) {
            return null;
        }
    }
}
