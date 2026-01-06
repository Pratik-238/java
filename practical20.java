// Create a dynamic web application for performing CRUD (Create, Read, 
// Update, 
// Delete) operations using servlets and JSP. The application should allow users to interact with a database to manipulate data records. 

// product details). 

// retrieving records, updating records, deleting records).  t with users (e.g., display data, input forms for 
// adding/updating records). 

// perform database operations. 

ProductServlet.java

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import util.DBConnection;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handle POST (Create, Update, Delete) protected void doPost(HttpServletRequest
    // request, HttpServletResponse response) throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8"); // optional but safe
    String action = request.getParameter("action"); // Add / Update / Delete
    String name = request.getParameter("pname");
    String priceStr = request.getParameter("pprice");
    String pidStr = request.getParameter("pid");

    try(
    Connection con = DBConnection.getConnection())
    {

        if ("Add".equals(action)) {
            // CREATE
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO products(name, price) VALUES(?, ?)");
            ps.setString(1, name);
            ps.setDouble(2, Double.parseDouble(priceStr));
            ps.executeUpdate();

        } else if ("Update".equals(action)) {
            // UPDATE
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE products SET name=?, price=? WHERE id=?");
            ps.setString(1, name);
            ps.setDouble(2, Double.parseDouble(priceStr));
            ps.setInt(3, Integer.parseInt(pidStr));
            ps.executeUpdate();

        } else if ("Delete".equals(action)) {
            // DELETE
            PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE id=?");
            ps.setInt(1, Integer.parseInt(pidStr));
            ps.executeUpdate();
        }

    }catch(
    Exception e)
    {
        e.printStackTrace();
    }

    // Redirect back to index.jsp to show updated table
    // response.sendRedirect("index.jsp");
    }

    // Optionally, GET request can redirect to index.jsp
    protected void doGet(HttpServletRequest request, HttpServletResponse response)             throws ServletException, IOException {         response.sendRedirect("index.jsp"); 
    }
}

DBConnection.java
package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class practical20 {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet",
                    "root",
                    "mysqlpasswordthisis");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return con;
    }

}

    Index.jsp<%@page import="java.sql.*, util.DBConnection"%><html><body>

    <h2>Product Management (CRUD)</h2> 
     
    <!-- CREATE / ADD PRODUCT --> 
    <form action="ProductServlet" method="post"> 
        Name: <input type="text" name="pname" required> 
        Price: <input type="number" step="0.01" name="pprice" required> 
        <input type="submit" name="action" value="Add"> 
    </form> 
 
    <hr> 
 
    <!-- UPDATE PRODUCT --> 
    <form action="ProductServlet" method="post"> 
        Product ID: <input type="number" name="pid" required> 
        New Name: <input type="text" name="pname"> 
        New Price: <input type="number" step="0.01" name="pprice"> 
        <input type="submit" name="action" value="Update"> 
    </form> 
 
    <hr> 
 
    <!-- DELETE PRODUCT --> 
    <form action="ProductServlet" method="post"> 
        Product ID: <input type="number" name="pid" required> 
        <input type="submit" name="action" value="Delete"> 
    </form> 
 
    <hr> 
 
    <!-- READ / SHOW ALL PRODUCTS --> 
    <h3>Existing Products</h3> 
    <table border="1"> 
        <tr><th>ID</th><th>Name</th><th>Price</th></tr> 
        <% 
            Connection con = null; 
            Statement st = null; 
            ResultSet rs = null;             try { 
                con = DBConnection.getConnection();                 st = con.createStatement(); 
                rs = st.executeQuery("SELECT * FROM products");                 while (rs.next()) { 
        %> 
        <tr> 
            <td><%= rs.getInt("id") %></td> 
            <td><%= rs.getString("name") %></td> 
            <td><%= rs.getDouble("price") %></td> 
        </tr> 
        <% 
                } 
            } catch(Exception e) { 
                e.printStackTrace();             } finally {                 try { if(rs != null) rs.close(); } catch(Exception e) {}                 try { if(st != null) st.close(); } catch(Exception e) {}                 try { if(con != null) con.close(); } catch(Exception e) {} 
            } 
        %> 
    </table> 
</body> 
</html>
