package Day29;

import java.sql.*;
import java.util.List;

public class DBUtils {

    public static void saveToDatabase(List<Employee> employees) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "password";

        Connection conn = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO employees (id, name, salary, department) VALUES (?, ?, ?, ?)");

        for (Employee e : employees) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setDouble(3, e.getSalary());
            ps.setString(4, e.getDepartment());
            ps.executeUpdate();
        }

        ps.close();
        conn.close();
        System.out.println("✅ All employees saved to DB!");
    }
}
