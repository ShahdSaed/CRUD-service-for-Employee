package com.example.springLap;

import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private List<Employee> employees = new ArrayList<>();

    public void createEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee added: " + employee);
    }

    public boolean deleteEmployee(int employeeId) {
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getEmployeeId() == employeeId) {
                iterator.remove();
                System.out.println("Employee removed: " + emp);
                return true;
            }
        }
        System.out.println("Employee with ID " + employeeId + " not found!");
        return false;
    }

    public void listEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            System.out.println("Employees List:");
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        }
    }
}
