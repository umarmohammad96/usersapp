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

@WebServlet("/deleteUser")
public class DeleteUserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // TODO: Read the user ID from the request parameter
        int id = (int) request.getParameter("id");

        try {

            // TODO: Get the database connection
            Connection con = DBUtil.getConnection();

            // TODO: Create the PreparedStatement object

            PreparedStatement ps = con.prepareStatement(
                    "delete from users where id=?");

            // TODO: Set the ID value in the query
            ps.setInt(1,id);
            // TODO: Execute the delete query
            ps.executeUpdate();
            // TODO: Redirect to the View Users page
            request.sendRedirect("viewUsers")
        } catch (Exception e) {

            // TODO: Print the exception
            e.printStackTrace();

        }
    }
}
