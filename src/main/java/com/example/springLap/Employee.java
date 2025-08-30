package com.example.springLap;

public class Employee {

    private int employeeId;
    private String firstName;
    private double salary;
    private Department department;

    public Employee() {
    }

    public Employee(int employeeId, String firstName, double salary, Department department) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.salary = salary;
        this.department = department;
    }

    // Getters & Setters
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee [id=" + employeeId + ", name=" + firstName +
                ", salary=" + salary + ", department=" + department + "]";
    }
}
