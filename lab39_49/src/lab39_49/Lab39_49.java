package lab39_49;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Lab39_49 {
    static final String URL = "jdbc:mysql://localhost:3306/chitkara_java_labS";
    static final String USERNAME = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n=== JDBC Student Management System ===");
                System.out.println("1. Insert Student (Create)");
                System.out.println("2. Fetch All Students into ArrayList (Read)");
                System.out.println("3. Update Student Marks (Update)");
                System.out.println("4. Delete Student (Delete)");
                System.out.println("5. Display DatabaseMetaData & ResultSetMetaData");
                System.out.println("6. Transaction Management (Commit & Rollback)");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertStudent(conn, sc);
                        break;
                    case 2:
                        readStudentsToList(conn);
                        break;
                    case 3:
                        updateStudent(conn, sc);
                        break;
                    case 4:
                        deleteStudent(conn, sc);
                        break;
                    case 5:
                        showMetadata(conn);
                        break;
                    case 6:
                        transactionDemo(conn);
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    static void insertStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        String sql = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setDouble(4, marks);
            ps.executeUpdate();
            System.out.println("Student inserted successfully.");
        }
    }

    static void readStudentsToList(Connection conn) throws SQLException {
        List<Student> studentList = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Student")) {
            while (rs.next()) {
                studentList.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks")));
            }
        }
        System.out.println("\n--- ArrayList<Student> (" + studentList.size() + " records) ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    static void updateStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new Marks: ");
        double marks = sc.nextDouble();

        String sql = "UPDATE Student SET marks = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, marks);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student updated." : "ID not found.");
        }
    }

    static void deleteStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM Student WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted." : "ID not found.");
        }
    }

    static void showMetadata(Connection conn) throws SQLException {
        DatabaseMetaData dbMeta = conn.getMetaData();
        System.out.println("\n--- DatabaseMetaData ---");
        System.out.println("Database Product : " + dbMeta.getDatabaseProductName());
        System.out.println("Database Version : " + dbMeta.getDatabaseProductVersion());
        System.out.println("JDBC Driver      : " + dbMeta.getDriverName());

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Student LIMIT 1")) {
            ResultSetMetaData rsMeta = rs.getMetaData();
            int cols = rsMeta.getColumnCount();
            System.out.println("\n--- ResultSetMetaData (Columns: " + cols + ") ---");
            for (int i = 1; i <= cols; i++) {
                System.out.printf("Column %d: %s (%s)%n",
                        i, rsMeta.getColumnName(i), rsMeta.getColumnTypeName(i));
            }
        }
    }

    static void transactionDemo(Connection conn) {
        try {
            conn.setAutoCommit(false); // Start transaction
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE Student SET marks = marks + 2 WHERE course = 'CSE'")) {
                int updated = ps.executeUpdate();
                System.out.println("Bonus +2 marks staged for " + updated + " CSE student(s).");
            }
            conn.commit(); // Commit transaction
            System.out.println("Transaction committed successfully!");
        } catch (SQLException e) {
            try {
                conn.rollback(); // Rollback on failure
                System.out.println("Transaction rolled back due to error!");
            } catch (SQLException ex) {
                printSQLException(ex);
            }
            printSQLException(e);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ignored) {}
        }
    }

    static void printSQLException(SQLException e) {
        System.err.println("SQLState  : " + e.getSQLState());
        System.err.println("ErrorCode : " + e.getErrorCode());
        System.err.println("Message   : " + e.getMessage());
    }
}