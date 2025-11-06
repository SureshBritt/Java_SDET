package Day29;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// ------------ Exercise136: Employee class with constructor & toString ------------
class Employeee implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String role;
    private double salary;

    public Employeee(int id, String name, String role, double salary) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getRole() { return role; }

    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{id=" + id +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Day29EmployeeSerialization {

    // ---------- JDBC config for Exercise140 ----------
    // 🔁 Change these to match your MySQL setup
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/your_db_name";
    private static final String DB_USER = "your_username";
    private static final String DB_PASS = "your_password";

    // Expected table:
    // CREATE TABLE employees (
    //   id INT PRIMARY KEY,
    //   name  VARCHAR(100),
    //   role  VARCHAR(50),
    //   salary DOUBLE
    // );

    public static void main(String[] args) {

        System.out.println("=== Day 29 Practice Tasks ===\n");

        // ---------- Exercise137: Add employees to ArrayList and print ----------
        System.out.println("1️⃣ Exercise136 & 137 – Employee class + ArrayList");

        List<Employeee> employees = new ArrayList<>();
        employees.add(new Employeee(101, "Suresh", "SDET", 95000.0));
        employees.add(new Employeee(102, "Anita", "QA Lead", 110000.0));
        employees.add(new Employeee(103, "John", "Automation Engineer", 90000.0));

        System.out.println("Employees in list:");
        for (Employeee e : employees) {
            System.out.println(e);
        }

        // ---------- Exercise138: Serialize employee list to file ----------
        System.out.println("\n2️⃣ Exercise138 – Serialize employee list to file");
        String fileName = "employees.ser";
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(fileName))) {

            oos.writeObject(employees);
            System.out.println("✅ Employee list serialized to: " + new File(fileName).getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error during serialization: " + e.getMessage());
        }

        // ---------- Exercise139: Read & display employees from file ----------
        System.out.println("\n3️⃣ Exercise139 – Deserialize employee list from file");
        List<Employeee> loadedEmployees = null;
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(fileName))) {

            // unchecked cast is safe here because we know what we wrote
            @SuppressWarnings("unchecked")
            List<Employeee> listFromFile = (List<Employeee>) ois.readObject();
            loadedEmployees = listFromFile;

            System.out.println("Employees read from file:");
            for (Employeee e : loadedEmployees) {
                System.out.println(e);
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error during deserialization: " + e.getMessage());
        }

        // ---------- Exercise140: Insert all employees into MySQL using JDBC ----------
        System.out.println("\n4️⃣ Exercise140 – Insert all employees into MySQL DB via JDBC");

        // Use the list loaded from file if available; otherwise use original list
        List<Employeee> toInsert = (loadedEmployees != null) ? loadedEmployees : employees;

        try {
            insertEmployeesIntoDB(toInsert);
            System.out.println("✅ All employees inserted into DB (if not already present).");
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
    }

    // Helper method for Exercise140
    private static void insertEmployeesIntoDB(List<Employeee> employees) throws SQLException {
        // Load driver if needed (for older setups):
        // Class.forName("com.mysql.cj.jdbc.Driver");

        String insertSql =
                "INSERT INTO employees (id, name, role, salary) VALUES (?,?,?,?) " +
                "ON DUPLICATE KEY UPDATE name = VALUES(name), role = VALUES(role), salary = VALUES(salary)";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = con.prepareStatement(insertSql)) {

            for (Employeee e : employees) {
                ps.setInt(1, e.getId());
                ps.setString(2, e.getName());
                ps.setString(3, e.getRole());
                ps.setDouble(4, e.getSalary());
                ps.addBatch();
            }

            int[] results = ps.executeBatch();
            System.out.println("Inserted/updated rows count: " + results.length);
        }
    }
}
