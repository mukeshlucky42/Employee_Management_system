package com.example.ems;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            EmployeeManager manager = new EmployeeManager(Path.of("data", "employees.db"));
            System.out.println("====================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("====================================");
            runMenu(manager);
        } catch (IOException ex) {
            System.err.println("Could not open employee storage: " + ex.getMessage());
        }
    }

    private static void runMenu(EmployeeManager manager) throws IOException {
        while (true) {
            System.out.println("\n1. Register employee");
            System.out.println("2. List employees");
            System.out.println("3. Update employee");
            System.out.println("4. Delete employee");
            System.out.println("5. Find employee by ID");
            System.out.println("0. Exit");
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> register(manager);
                    case 2 -> list(manager);
                    case 3 -> update(manager);
                    case 4 -> delete(manager);
                    case 5 -> find(manager);
                    case 0 -> { System.out.println("Thank you. Goodbye!"); return; }
                    default -> System.out.println("Please choose a listed option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            } catch (IOException ex) {
                System.out.println("Storage error: " + ex.getMessage());
            }
        }
    }

    private static void register(EmployeeManager manager) throws IOException {
        System.out.println("\n--- Register employee ---");
        Employee e = manager.register(readText("Name: "), readText("Email: "),
                readText("Department: "), readSalary("Salary: "));
        System.out.println("Employee registered. Assigned ID: " + e.getId());
    }

    private static void list(EmployeeManager manager) {
        List<Employee> employees = manager.listAll();
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        printHeader();
        employees.forEach(System.out::println);
    }

    private static void update(EmployeeManager manager) throws IOException {
        int id = readInt("Employee ID to update: ");
        if (manager.findById(id).isEmpty()) {
            System.out.println("No employee found with ID " + id + ".");
            return;
        }
        System.out.println("Enter the employee's complete updated details.");
        manager.update(id, readText("New name: "), readText("New email: "),
                readText("New department: "), readSalary("New salary: "));
        System.out.println("Employee updated successfully.");
    }

    private static void delete(EmployeeManager manager) throws IOException {
        int id = readInt("Employee ID to delete: ");
        if (manager.findById(id).isEmpty()) {
            System.out.println("No employee found with ID " + id + ".");
            return;
        }
        String confirmation = readText("Type YES to confirm deletion: ");
        if (!confirmation.equals("YES")) {
            System.out.println("Deletion cancelled.");
            return;
        }
        System.out.println(manager.delete(id) ? "Employee deleted." : "Employee was not found.");
    }

    private static void find(EmployeeManager manager) {
        int id = readInt("Employee ID: ");
        manager.findById(id).ifPresentOrElse(e -> {
            printHeader();
            System.out.println(e);
        }, () -> System.out.println("No employee found with ID " + id + "."));
    }

    private static void printHeader() {
        System.out.printf("%-5s %-22s %-30s %-18s %10s%n",
                "ID", "NAME", "EMAIL", "DEPARTMENT", "SALARY");
        System.out.println("-".repeat(90));
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        String value = INPUT.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("This field cannot be empty.");
        return value;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try { return Integer.parseInt(INPUT.nextLine().trim()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Enter a whole number."); }
    }

    private static double readSalary(String prompt) {
        System.out.print(prompt);
        try { return Double.parseDouble(INPUT.nextLine().trim()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Enter a valid numeric salary."); }
    }
}
