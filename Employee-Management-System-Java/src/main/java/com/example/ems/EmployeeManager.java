package com.example.ems;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.Base64;

/**
 * Stores employee records in a small local text file.
 * Each text field is Base64-encoded so separators in names are safe.
 */
public class EmployeeManager {
    private final Map<Integer, Employee> employees = new LinkedHashMap<>();
    private final Path dataFile;
    private int nextId = 1;

    public EmployeeManager(Path dataFile) throws IOException {
        this.dataFile = dataFile;
        load();
    }

    public Employee register(String name, String email, String department, double salary) throws IOException {
        ensureEmailAvailable(email, null);
        Employee employee = new Employee(nextId++, name, email, department, salary);
        employees.put(employee.getId(), employee);
        save();
        return employee;
    }

    public List<Employee> listAll() {
        return Collections.unmodifiableList(new ArrayList<>(employees.values()));
    }

    public Optional<Employee> findById(int id) {
        return Optional.ofNullable(employees.get(id));
    }

    public void update(int id, String name, String email, String department, double salary)
            throws IOException {
        Employee current = employees.get(id);
        if (current == null) throw new IllegalArgumentException("No employee found with ID " + id + ".");
        ensureEmailAvailable(email, id);
        current.setName(name);
        current.setEmail(email);
        current.setDepartment(department);
        current.setSalary(salary);
        save();
    }

    public boolean delete(int id) throws IOException {
        if (employees.remove(id) == null) return false;
        save();
        return true;
    }

    private void ensureEmailAvailable(String email, Integer exceptId) {
        String normalized = email == null ? "" : email.trim();
        for (Employee employee : employees.values()) {
            if (!Objects.equals(employee.getId(), exceptId)
                    && employee.getEmail().equalsIgnoreCase(normalized)) {
                throw new IllegalArgumentException("That email address is already registered.");
            }
        }
    }

    private void load() throws IOException {
        if (!Files.exists(dataFile)) return;
        int maxId = 0;
        for (String line : Files.readAllLines(dataFile, StandardCharsets.UTF_8)) {
            if (line.isBlank()) continue;
            String[] parts = line.split("\\|", -1);
            if (parts.length != 5) continue; // Ignore malformed records rather than crashing.
            try {
                int id = Integer.parseInt(parts[0]);
                String name = decode(parts[1]);
                String email = decode(parts[2]);
                String department = decode(parts[3]);
                double salary = Double.parseDouble(parts[4]);
                employees.put(id, new Employee(id, name, email, department, salary));
                maxId = Math.max(maxId, id);
            } catch (RuntimeException ex) {
                // A damaged row is skipped; the remaining valid rows can still load.
            }
        }
        nextId = maxId + 1;
    }

    private void save() throws IOException {
        Path parent = dataFile.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        List<String> lines = new ArrayList<>();
        for (Employee e : employees.values()) {
            lines.add(e.getId() + "|" + encode(e.getName()) + "|" + encode(e.getEmail())
                    + "|" + encode(e.getDepartment()) + "|" + e.getSalary());
        }
        Files.write(dataFile, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
