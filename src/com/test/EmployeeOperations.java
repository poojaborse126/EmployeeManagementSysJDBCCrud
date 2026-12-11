
package com.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeOperations {

    Scanner sc = new Scanner(System.in);

    // Common Display Method
    public void display(ResultSet rs) throws SQLException {

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println("--------------------------------");
            System.out.println("Employee ID : " + rs.getInt("eid"));
            System.out.println("Name        : " + rs.getString("name"));
            System.out.println("Email       : " + rs.getString("email"));
            System.out.println("Mobile      : " + rs.getLong("mobile"));
            System.out.println("Department  : " + rs.getString("department"));
            System.out.println("Designation : " + rs.getString("designation"));
            System.out.println("Salary      : " + rs.getDouble("salary"));
            System.out.println("City        : " + rs.getString("city"));
            System.out.println("Experience  : " + rs.getInt("experience"));
            System.out.println("Age         : " + rs.getInt("age"));
        }

        if (!found) {
            System.out.println("No Employee Found!");
        }
    }

    // 1. Add Employee
    public void addEmployee() {

        String sql = "INSERT INTO employee(name,email,mobile,department,designation,salary,city,experience,age) VALUES(?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Mobile: ");
            long mobile = Long.parseLong(sc.nextLine());

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter Experience: ");
            int experience = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setLong(3, mobile);
            ps.setString(4, department);
            ps.setString(5, designation);
            ps.setDouble(6, salary);
            ps.setString(7, city);
            ps.setInt(8, experience);
            ps.setInt(9, age);

            int result = ps.executeUpdate();

            if (result > 0)
                System.out.println("Employee Added Successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Numeric Input!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062)
                System.out.println("Email Already Exists!");
            else
                System.out.println(e);
        }
    }

    // 2. Get All Employees
    public void getAllEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            display(rs);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 3. Get Employee By ID
    public void getEmployeeById(int eid) {

        String sql = "SELECT * FROM employee WHERE eid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eid);

            try (ResultSet rs = ps.executeQuery()) {
                display(rs);
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 4. Update Employee
    public void updateEmployee(int eid) {

        String sql = "UPDATE employee SET name=?,email=?,mobile=?,department=?,designation=?,salary=?,city=?,experience=?,age=? WHERE eid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Email: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Mobile: ");
            ps.setLong(3, Long.parseLong(sc.nextLine()));

            System.out.print("Enter Department: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Enter Designation: ");
            ps.setString(5, sc.nextLine());

            System.out.print("Enter Salary: ");
            ps.setDouble(6, Double.parseDouble(sc.nextLine()));

            System.out.print("Enter City: ");
            ps.setString(7, sc.nextLine());

            System.out.print("Enter Experience: ");
            ps.setInt(8, Integer.parseInt(sc.nextLine()));

            System.out.print("Enter Age: ");
            ps.setInt(9, Integer.parseInt(sc.nextLine()));

            ps.setInt(10, eid);

            int result = ps.executeUpdate();

            System.out.println(result > 0 ?
                    "Employee Updated Successfully!" :
                    "Employee ID Not Found!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Numeric Input!");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 5. Delete Employee
    public void deleteEmployee(int eid) {

        String sql = "DELETE FROM employee WHERE eid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eid);

            int result = ps.executeUpdate();

            System.out.println(result > 0 ?
                    "Employee Deleted Successfully!" :
                    "Employee ID Not Found!");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // Common Search Method
    public void searchEmployee(String sql, String value) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, value);

            try (ResultSet rs = ps.executeQuery()) {
                display(rs);
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 6. Search Employee By Name
    public void getEmployeeByName(String name) {

        String sql = "SELECT * FROM employee WHERE name LIKE ?";

        searchEmployee(sql, "%" + name + "%");
    }

    // 7. Search Employee By Email
    public void getEmployeeByEmail(String email) {

        String sql = "SELECT * FROM employee WHERE email=?";

        searchEmployee(sql, email);
    }

    // 8. Search Employee By Department
    public void getEmployeeByDepartment(String dept) {

        String sql = "SELECT * FROM employee WHERE department=?";

        searchEmployee(sql, dept);
    }

    // 9. Search Employee By City
    public void getEmployeeByCity(String city) {

        String sql = "SELECT * FROM employee WHERE city=?";

        searchEmployee(sql, city);
    }

    // 10. Search Employee By Designation
    public void getEmployeeByDesignation(String designation) {

        String sql = "SELECT * FROM employee WHERE designation=?";

        searchEmployee(sql, designation);
    }

    // Common Salary Search Method
    public void salarySearch(String sql, double salary) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);

            try (ResultSet rs = ps.executeQuery()) {
                display(rs);
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 11. Salary Greater Than
    public void getEmployeesBySalaryGreaterThan(double salary) {

        String sql = "SELECT * FROM employee WHERE salary>?";

        salarySearch(sql, salary);
    }

    // 12. Salary Less Than
    public void getEmployeesBySalaryLessThan(double salary) {

        String sql = "SELECT * FROM employee WHERE salary<?";

        salarySearch(sql, salary);
    }

    // 13. Salary Range
    public void getEmployeesBySalaryRange(double min, double max) {

        String sql = "SELECT * FROM employee WHERE salary BETWEEN ? AND ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, min);
            ps.setDouble(2, max);

            try (ResultSet rs = ps.executeQuery()) {
                display(rs);
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 14. Highest Salary Employee
    public void getHighestSalaryEmployee() {

        String sql = "SELECT * FROM employee WHERE salary=(SELECT MAX(salary) FROM employee)";

        executeSelect(sql);
    }

    // 15. Lowest Salary Employee
    public void getLowestSalaryEmployee() {

        String sql = "SELECT * FROM employee WHERE salary=(SELECT MIN(salary) FROM employee)";

        executeSelect(sql);
    }

    // 16. Total Employee Count
    public void getTotalEmployeeCount() {

        String sql = "SELECT COUNT(*) AS total FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Total Employees: " + rs.getInt("total"));
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 17. Sort Employees By Salary
    public void sortEmployeesBySalary() {

        String sql = "SELECT * FROM employee ORDER BY salary ASC";

        executeSelect(sql);
    }

    // 18. Sort Employees By Name
    public void sortEmployeesByName() {

        String sql = "SELECT * FROM employee ORDER BY name ASC";

        executeSelect(sql);
    }

    // 19. Update Employee Salary
    public void updateEmployeeSalary(int eid, double salary) {

        String sql = "UPDATE employee SET salary=? WHERE eid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, eid);

            int result = ps.executeUpdate();

            System.out.println(result > 0 ?
                    "Salary Updated Successfully!" :
                    "Employee ID Not Found!");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 20. Update Employee Department
    public void updateEmployeeDepartment(int eid, String dept) {

        String sql = "UPDATE employee SET department=? WHERE eid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dept);
            ps.setInt(2, eid);

            int result = ps.executeUpdate();

            System.out.println(result > 0 ?
                    "Department Updated Successfully!" :
                    "Employee ID Not Found!");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // Common SELECT Method
    public void executeSelect(String sql) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            display(rs);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // ===================================
    // BONUS CHALLENGES
    // ===================================

    // Bonus 1. Second Highest Salary
    public void getSecondHighestSalaryEmployee() {

        String sql = "SELECT * FROM employee WHERE salary="
                   + "(SELECT DISTINCT salary FROM employee ORDER BY salary DESC LIMIT 1 OFFSET 1)";

        executeSelect(sql);
    }

    // Bonus 2. Third Highest Salary
    public void getThirdHighestSalaryEmployee() {

        String sql = "SELECT * FROM employee WHERE salary="
                   + "(SELECT DISTINCT salary FROM employee ORDER BY salary DESC LIMIT 1 OFFSET 2)";

        executeSelect(sql);
    }

    // Bonus 3. Department Wise Employee Count
    public void getDepartmentWiseEmployeeCount() {

        String sql = "SELECT department,COUNT(*) AS total FROM employee GROUP BY department";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getString("department") + " : "
                    + rs.getInt("total")
                );
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // Bonus 4. Experience More Than 5 Years
    public void getEmployeesWithMoreThanFiveYearsExperience() {

        String sql = "SELECT * FROM employee WHERE experience>5";

        executeSelect(sql);
    }

    // Bonus 5. Average Salary
    public void getAverageSalary() {

        String sql = "SELECT AVG(salary) AS averageSalary FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Average Salary: "
                        + rs.getDouble("averageSalary"));
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // Bonus 6. Duplicate Email Prevention
    // Implemented using UNIQUE constraint on email column
    // and duplicate-key handling in addEmployee().

    // Bonus 7. Top 3 Highest Paid Employees
    public void getTopThreeHighestPaidEmployees() {

        String sql = "SELECT * FROM employee ORDER BY salary DESC LIMIT 3";

        executeSelect(sql);
    }

    // Bonus 8. Delete Employees Below Given Salary
    public void deleteEmployeesBelowSalary(double salary) {

        String sql = "DELETE FROM employee WHERE salary<?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);

            int result = ps.executeUpdate();

            System.out.println("Employees Deleted: " + result);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // Bonus 9. Employee Names Starting With A
    public void getEmployeesWhoseNamesStartWithA() {

        String sql = "SELECT * FROM employee WHERE name LIKE 'A%'";

        executeSelect(sql);
    }

    // Bonus 10. Department Having Maximum Employees
    public void getDepartmentWithMaximumEmployees() {

        String sql = "SELECT department,COUNT(*) AS total FROM employee "
                   + "GROUP BY department ORDER BY total DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Department: "
                        + rs.getString("department"));

                System.out.println("Employee Count: "
                        + rs.getInt("total"));
            } else {
                System.out.println("No Employees Found!");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
