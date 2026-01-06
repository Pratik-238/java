// Develop a servlet that handles form submission from a web page. The
// servlet
// should extract form parameters (such as name, email, etc.), process them, and
// display the submitted data back to the user.

// requests.

// , validate inputs, perform calculations).
UserServlet.java

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UserServlet")
public class practical18
        extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Extract parameters from the form
        String name = request.getParameter("userName");
        String email = request.getParameter("userEmail");

        // Simple Output
        out.println("<html><body>");
        out.println("<h3>Data Received Successfully!</h3>");
        out.println("Name: " + name + "<br>");
        out.println("Email: " + email);
        out.println("</body></html>");
    }
}

Index.html<!DOCTYPE html><html><body><h2>Enter Your Details</h2><form action="UserServlet"method="post">Name:<
input type = "text"name="userName"><br><br>Email:<
input type = "email"name="userEmail"><br><br><
input type = "submit"value="Submit"></form></body></html
>
