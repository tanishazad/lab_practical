package lab28_33;

import java.sql.*;

public class StudentDatabaseHelper {
    static final String URL = "jdbc:mysql://localhost:3306/chitkara_java_lab";
    static final String USERNAME = "root";
    static final String PASSWORD = "your_password";

    public void runJdbcOperations() {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Statement stmt = conn.createStatement()) {

            System.out.println("Connected to MySQL Workbench database successfully!");

            // 1. Create Student table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS Student ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "course VARCHAR(50), "
                    + "marks DOUBLE)";
            stmt.executeUpdate(createTableSQL);
            System.out.println("Table 'Student' verified/created.");

            // 2. Insert records using Statement
            stmt.executeUpdate("REPLACE INTO Student VALUES (101, 'Tanish', 'CSE', 92.5)");
            stmt.executeUpdate("REPLACE INTO Student VALUES (102, 'Aarav', 'ECE', 85.0)");
            System.out.println("Sample records inserted.");

            // 3. Select and display records
            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
            System.out.println("\n--- Student Table Records ---");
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