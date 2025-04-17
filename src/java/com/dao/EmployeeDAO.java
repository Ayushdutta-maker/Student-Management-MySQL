package com.dao;

import java.sql.*;
import java.util.*;
import com.db.Employee;
import com.db.DBConnection;

public class EmployeeDAO {

    // Get all employees from the database
    public static List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM employees")) {

            while (rs.next()) {
                Employee e = new Employee();
                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setEmail(rs.getString("email"));
                e.setDepartment(rs.getString("department"));
                list.add(e);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    // Get one employee by ID
    public static Employee getEmployeeById(int id) {
        Employee e = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM employees WHERE id = ?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Employee();
                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setEmail(rs.getString("email"));
                e.setDepartment(rs.getString("department"));
            }
        } catch (SQLException ex) {
            System.out.println("Error fetching employee by ID: " + ex.getMessage());
            ex.printStackTrace();
        }
        return e;
    }

    // Add new employee
    public static int addEmployee(Employee emp) {
        int status = 0;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO employees(name, email, department) VALUES (?, ?, ?)")) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());

            status = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
            e.printStackTrace();
        }
        return status;
    }

    // Update existing employee
    public static int updateEmployee(Employee emp) {
        int status = 0;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("UPDATE employees SET name = ?, email = ?, department = ? WHERE id = ?")) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setInt(4, emp.getId());

            status = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
            e.printStackTrace();
        }
        return status;
    }

    // Delete employee by ID
    public static int deleteEmployee(int id) {
        int status = 0;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM employees WHERE id = ?")) {

            ps.setInt(1, id);
            status = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            e.printStackTrace();
        }
        return status;
    }
}
