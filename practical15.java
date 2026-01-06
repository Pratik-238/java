
// Develop a Java application to perform CRUD operations on a student database using JDBC.   database schema for a student table with fields like student_id, 
// name, age, and grade. 

// records, and delete records.  ption handling to manage SQL exceptions. 

import java.sql.*;

public class practical15 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/db_jdbc";
        String user = "root";
        String password = "root";

        try {
            // Load MySQL JDBC Driver (optional for newer versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(url, user, password);
                    Statement stmt = conn.createStatement()) {

                // Create table if it does not exist
                stmt.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS student (" +
                                "student_id INT PRIMARY KEY AUTO_INCREMENT, " +
                                "name VARCHAR(50), " +
                                "age INT, " +
                                "grade VARCHAR(10))");

                // Insert records
                stmt.executeUpdate("INSERT INTO student (name, age, grade) VALUES ('mahesh', 20, 'A++')");
                stmt.executeUpdate("INSERT INTO student (name, age, grade) VALUES ('mukesh', 22, 'B+')");

                // Update record (example)
                stmt.executeUpdate("UPDATE student SET grade='A+' WHERE name='mukesh'");

                // Delete record (example)
                stmt.executeUpdate("DELETE FROM student WHERE name='NonExistingStudent'");

                // Select and display records
                ResultSet rs = stmt.executeQuery("SELECT * FROM student");
                System.out.println("ID | Name | Age | Grade");
                System.out.println("------------------------");
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("student_id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getInt("age") + " | " +
                                    rs.getString("grade"));
                }
            }

        } catch (SQLException e) {
            System.out.println("SQL Exception:");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }
}
