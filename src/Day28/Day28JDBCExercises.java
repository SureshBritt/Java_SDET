package Day28;

import java.sql.*;

// ------------ DBUtils for Exercise135 (and reused by others) ------------
class DBUtils {

    // ⚠️ Change these for your DB
    private static final String URL      = "jdbc:mysql://localhost:3306/your_db_name";
    private static final String USER     = "your_username";
    private static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        // If driver isn’t auto-loaded, uncomment:
        // Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Used for Exercises 131 & 132 & 135
    static void printAllEmployees() throws SQLException {
        String sql = "SELECT id, name, role, salary FROM employees";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Name       | Role        | Salary");
            System.out.println("-----------------------------------------");
            while (rs.next()) {
                System.out.printf("%d | %-10s | %-10s | %.2f%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getDouble("salary"));
            }
        }
    }

    static void printEmployeeById(int id) throws SQLException {
        String sql = "SELECT id, name, role, salary FROM employees WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Employee %d: %s (%s), salary=%.2f%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("role"),
                            rs.getDouble("salary"));
                } else {
                    System.out.println("No employee found with id = " + id);
                }
            }
        }
    }

    static boolean insertEmployee(String name, String role, double salary) throws SQLException {
        String sql = "INSERT INTO employees (name, role, salary) VALUES (?,?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setString(2, role);
            ps.setDouble(3, salary);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        int newId = keys.getInt(1);
                        System.out.println("Inserted employee with ID: " + newId);
                    }
                }
            }
            return rows > 0;
        }
    }

    static int updateEmployeeSalary(int id, double newSalary) throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            return ps.executeUpdate(); // returns affected rows
        }
    }

    static int deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    // For Bonus – simple verification method
    static boolean isEmployeePresentWithName(int id, String expectedName) throws SQLException {
        String sql = "SELECT name FROM employees WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false;
                String actualName = rs.getString("name");
                return expectedName.equals(actualName);
            }
        }
    }
}

// ------------ Main class with all exercises 131–135 ------------
public class Day28JDBCExercises {

    public static void main(String[] args) {
        System.out.println("=== Day 28 – JDBC & MySQL Practice ===\n");

        try {
            // Exercise131: Connect & print all records
            System.out.println("1️⃣ Exercise131 – Print all employee records");
            DBUtils.printAllEmployees();

            // Exercise132: PreparedStatement to fetch by ID
            System.out.println("\n2️⃣ Exercise132 – Fetch employee by ID (PreparedStatement)");
            int searchId = 1; // change as needed
            DBUtils.printEmployeeById(searchId);

            // Exercise133: Insert a new record
            System.out.println("\n3️⃣ Exercise133 – Insert new employee");
            boolean inserted = DBUtils.insertEmployee("Suresh_Auto", "SDET", 95000.00);
            System.out.println("Insert success? " + inserted);

            // Exercise134: Update & Delete a record
            System.out.println("\n4️⃣ Exercise134 – Update & Delete using JDBC");
            int updateId = 1; // change to an existing ID
            int updatedRows = DBUtils.updateEmployeeSalary(updateId, 99999.99);
            System.out.println("Rows updated: " + updatedRows);

            int deleteId = 2; // change to an existing ID to test
            int deletedRows = DBUtils.deleteEmployee(deleteId);
            System.out.println("Rows deleted: " + deletedRows);

            // Exercise135: Bonus – verify DB after “API test”
            System.out.println("\n5️⃣ Exercise135 – DBUtils for API verification (mock)");

            // Imagine: API test created employee with id = 10 and name = "API_User"
            int apiCreatedId = 10;
            String expectedNameFromAPI = "API_User";

            boolean isConsistent = DBUtils.isEmployeePresentWithName(apiCreatedId, expectedNameFromAPI);
            if (isConsistent) {
                System.out.println("✅ DB verification passed for API-created employee " + apiCreatedId);
            } else {
                System.out.println("❌ DB verification FAILED for employee " + apiCreatedId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
