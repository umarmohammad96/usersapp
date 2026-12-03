package com.app.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.util.DBUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Connection con = DBUtil.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "insert into loginusers(username, password) values(?, ?)");
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();
            ps.close();

            PreparedStatement ps2 = con.prepareStatement(
                    "insert into users(name, email) values(?, ?)");
            ps2.setString(1, username);
            ps2.setString(2, email);
            ps2.executeUpdate();
            ps2.close();
            con.close();

            response.getWriter().println("""
                        <html><body>
                        <h2>Registration Successful</h2>
                        <a href='register.html'>Go Back To Register Page</a>
                        <br><br>
                        <a href='login.html'>Login Now</a>
                        </body></html>
                    """);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}