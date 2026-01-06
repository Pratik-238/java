// Develop a web application that includes user authentication using servlets
// and
// JavaServer Pages (JSP). Users should be able to log in with a username and
// password, and upon successful authentication, they should be redirected to a
// welcome pageCreate a servlet to handle user authentication.

// -memory storage
// or database).

// JSP.
LoginServlet.java

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class practical19
        extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get input from form
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // 2. Validate against predefined credentials (In-memory storage) if
        // ("admin".equals(user) && "12345".equals(pass)) {

        // 3. Create a session to keep track of the authenticated user HttpSession
        // session = request.getSession(); session.setAttribute("user", user);

        // 4. Redirect to welcome page response.sendRedirect("welcome.jsp");
    }else

    {
        // If failed, send back to login with error request.setAttribute("errorMessage",
        // "Invalid Username or Password!");
        // request.getRequestDispatcher("login.jsp").forward(request, response);
    }}}

    Login.jsp<%@page language="java"contentType="text/html; charset=UTF-8"pageEncoding="UTF-8"%><!DOCTYPE html><html><head><title>Login Page</title></head><body><h2>User Login</h2><form action="LoginServlet"method="post">Username:<
    input type = "text"name="username"><br><br>Password:<
    input type = "password"name="password"><br><br><
    input type = "submit"value="Login"></form>

    <%--
    Display error message if
    login fails--%><p style="color:red;">${errorMessage}</p></body></html>

    Welcome.jsp<%@page language="java"contentType="text/html; charset=UTF-8"pageEncoding="UTF-8"%><!DOCTYPE html><html><body><%if(session.getAttribute("user")==null)
    {             response.sendRedirect("login.jsp"); 
        }%>

<h1>Welcome,<%=session.getAttribute("user")%>!</h1><p>You have
successfully logged
in using
Servlets and JSP.</p>

<a href="login.jsp">Logout</a> 
</body> 
</html>
