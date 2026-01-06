// Create a database schema named "University" with tables for storing student records. 
// d. Create a stored procedure named "getStudentById" that accepts a student ID as input and returns the corresponding student details. e. Populate the student table with sample data. 
// f.	Establish a JDBC connection to the "University" database. 
// g.	Write a Java method to invoke the "getStudentById" stored procedure using CallableStatement. 
// h.	Prompt the user to input a student ID. 
// i.	Pass the input student ID to the CallableStatement as a parameter. 
// j.	Execute the CallableStatement to retrieve the student details. 
// k.	Display the retrieved student details (e.g., ID, name, age, etc.) to the user. 

import java.sql.*;
import java.util.Scanner;

public class practical17 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL server
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/?useSSL=false",
                    "root",
                    "root");
                    Statement stmt = conn.createStatement()) {

                // Create database and use it
                stmt.execute("CREATE DATABASE IF NOT EXISTS University");
                stmt.execute("USE University");

                // Create students table
                stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
                        "id INT PRIMARY KEY, " +
                        "name VARCHAR(50), " +
                        "age INT)");

                // Insert sample data
                stmt.execute("INSERT IGNORE INTO students VALUES " +
                        "(1,'Komal',22)," +
                        "(2,'Riya',21)," +
                        "(3,'Amit',23)");

                // Create stored procedure
                stmt.execute("DROP PROCEDURE IF EXISTS getStudentById");
                stmt.execute(
                        "CREATE PROCEDURE getStudentById(IN sid INT) " +
                                "BEGIN SELECT * FROM students WHERE id=sid; END");

                // Prompt user for student ID
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                // Call stored procedure
                try (CallableStatement cstmt = conn.prepareCall("{CALL getStudentById(?)}")) {
                    cstmt.setInt(1, id);
                    ResultSet rs = cstmt.executeQuery();

                    // Display result
                    if (rs.next()) {
                        System.out.println("\nID: " + rs.getInt("id"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Age: " + rs.getInt("age"));
                    } else {
                        System.out.println("No student found!");
                    }
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("SQL Error:");
            e.printStackTrace();
        }
    }
}
