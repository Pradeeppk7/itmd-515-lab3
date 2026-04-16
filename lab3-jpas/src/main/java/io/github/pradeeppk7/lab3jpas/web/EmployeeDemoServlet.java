package io.github.pradeeppk7.lab3jpas.web;

import io.github.pradeeppk7.lab3jpas.entity.Department;
import io.github.pradeeppk7.lab3jpas.entity.Employee;
import io.github.pradeeppk7.lab3jpas.service.EmployeeService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet("/employee-demo")
public class EmployeeDemoServlet extends HttpServlet {

    @Inject
    private EmployeeService employeeService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");
        PrintWriter out = resp.getWriter();

        Integer empId = 1001;

        try {
            out.println("=== CREATE ===");
            employeeService.createEmployee(
                    empId,
                    "Pradeep Kumar",
                    "Junior Developer",
                    70000.0,
                    LocalDate.of(2026, 3, 18),
                    1
            );
            out.println("Employee created successfully.");

            out.println("\n=== FIND AFTER CREATE ===");
            Employee e1 = employeeService.findEmployee(empId);
            out.println(e1);

            out.println("\n=== UPDATE TITLE ===");
            employeeService.updateTitle(empId, "Senior Developer");
            out.println("Title updated successfully.");

            out.println("\n=== FIND AFTER UPDATE ===");
            Employee e2 = employeeService.findEmployee(empId);
            out.println(e2);

            out.println("\n=== UPDATE SALARY ===");
            employeeService.updateSalary(empId, 85000.0);
            out.println("Salary updated successfully.");

            out.println("\n=== FIND AFTER SALARY UPDATE ===");
            Employee e3 = employeeService.findEmployee(empId);
            out.println(e3);

            out.println("\n=== FIND DEPARTMENT ===");
            Department d = employeeService.findDepartment(1);
            if (d != null) {
                out.println("Department: dept_id=" + d.getDeptId() + ", dept_name=" + d.getDeptName());
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}