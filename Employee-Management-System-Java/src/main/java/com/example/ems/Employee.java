package com.example.ems;

import java.util.Objects;

public class Employee {
    private final int id;
    private String name;
    private String email;
    private String department;
    private double salary;

    public Employee(int id, String name, String email, String department, double salary) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        this.id = id;
        setName(name);
        setEmail(email);
        setDepartment(department);
        setSalary(salary);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setEmail(String email) {
        String value = requireText(email, "Email").toLowerCase();
        if (!value.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        this.email = value;
    }

    public void setDepartment(String department) {
        this.department = requireText(department, "Department");
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary must be a non-negative number.");
        }
        this.salary = salary;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return String.format("%-5d %-22s %-30s %-18s %10.2f",
                id, name, email, department, salary);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Employee employee && id == employee.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
