package lab34_38;

import java.sql.*;

public class JdbcStatementHelper {
    static final String URL = "jdbc:mysql://localhost:3306/chitkara_java_lab";
    static final String USERNAME = "root";
    static final String PASSWORD = "your_password";

    public void insertAndFetch() {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Statement stmt = conn.createStatement()) {

            // 1. Insert / Update records using Statement
            int r1 = stmt.executeUpdate("REPLACE INTO Student VALUES (103, 'Riya', 'CSE', 88.5)");
            int r2 = stmt.executeUpdate("REPLACE INTO Student VALUES (104, 'Kabir', 'IT', 79.0)");
            System.out.println("Rows inserted/updated: " + (r1 + r2));

            // 2. Retrieve filtered records using Statement
            String query = "SELECT id, name, course, marks FROM Student WHERE marks >= 80 ORDER BY marks DESC";
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n--- Students Scoring >= 80 ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %-10s | Course: %-6s | Marks: %.2f%n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getString("course"), rs.getDouble("marks"));
            }

        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}