// Create a Java program to demonstrate transaction management and rollbacks using JDBC. 

//  perations within a transaction, such as transferring 
// funds between bank accounts. 
//  ditions (e.g., if a transaction fails). 

//  e effect of commit and rollback operations on the database 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class practical16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection conn = null;
        Statement stmt = null;
        try {
            System.out.print("Enter Sender Account Number: ");
            int fromAcc = sc.nextInt();

            System.out.print("Enter Receiver Account Number: ");
            int toAcc = sc.nextInt();

            System.out.print("Enter Amount to Transfer: ");
            int amount = sc.nextInt();

            // Database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_jdbc",
                    "root",
                    "root");
            conn.setAutoCommit(false); // Start transaction stmt = conn.createStatement();

            // Debit query
            String debitQuery = "UPDATE accounts SET balance = balance - " + amount + " WHERE acc_no = " + fromAcc;

            // Credit query
            String creditQuery = "UPDATE accounts SET balance = balance + " + amount + " WHERE acc_no = " + toAcc;

            int debitResult = stmt.executeUpdate(debitQuery);
            int creditResult = stmt.executeUpdate(creditQuery);

            if (debitResult > 0 && creditResult > 0) {
                conn.commit();
                System.out.println("\nTransaction Successful!");
            } else {
                conn.rollback();
                System.out.println("\nTransaction Failed! Rolled back.");
            }

        } catch (Exception e) {
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                System.out.println("Rollback Error: " + ex.getMessage());
            }
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (stmt != null)
                    stmt.close();
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                System.out.println("Closing Error: " + e.getMessage());
            }
            sc.close();
        }
    }

}
