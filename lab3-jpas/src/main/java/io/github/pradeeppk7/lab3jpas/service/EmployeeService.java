package io.github.pradeeppk7.lab3jpas.service;

import io.github.pradeeppk7.lab3jpas.entity.Department;
import io.github.pradeeppk7.lab3jpas.entity.Employee;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDate;

@Stateless
public class EmployeeService {

    @PersistenceContext(unitName = "lab3PU")
    private EntityManager em;

    public void createEmployee(Integer empId, String fullName, String title,
                               Double salary, LocalDate hireDate, Integer deptId) {

        Department department = em.find(Department.class, deptId);
        if (department == null) {
            throw new IllegalArgumentException("Department not found: " + deptId);
        }

        Employee employee = new Employee(empId, fullName, title, salary, hireDate, department);
        em.persist(employee);
    }

    public Employee findEmployee(Integer empId) {
        return em.find(Employee.class, empId);
    }

    public void updateTitle(Integer empId, String newTitle) {
        Employee employee = em.find(Employee.class, empId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found: " + empId);
        }

        employee.setTitle(newTitle);
        // No em.merge()
        // Dirty checking will update on transaction commit
    }

    // Required TODO option
    public void updateSalary(Integer empId, Double newSalary) {
        Employee employee = em.find(Employee.class, empId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found: " + empId);
        }

        employee.setSalary(newSalary);
        // Dirty checking on commit
    }

    public Department findDepartment(Integer deptId) {
        return em.find(Department.class, deptId);
    }
}
