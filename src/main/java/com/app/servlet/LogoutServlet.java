package com.app.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // TODO: Get the existing session (do not create a new one)

        // TODO: Check whether the session exists

        {

            // TODO: Invalidate the session

        }

        // TODO: Set the response content type

        response.getWriter().println(
                "<h3 style='color:Green;'>Thank you for using the App</h3>");

        // TODO: Create the RequestDispatcher for login.html

        // TODO: Include the login page
    }
}
