package com.app.servlet;

import java.sql.Connection;
import java.sql.Statement;

import com.app.util.DBUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

@WebServlet(urlPatterns = "/init", loadOnStartup = 1)
public class DBInitServlet extends HttpServlet {
    @Override
    public void init() throws ServletException {
        try {
            Connection con = DBUtil.getConnection();
            Statement st = con.createStatement();

            String query1 = """
                    CREATE TABLE IF NOT EXISTS loginusers(
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        username VARCHAR(100),
                        password VARCHAR(100)
                    )
                    """;
            String query2 = """
                    CREATE TABLE IF NOT EXISTS users(
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100),
                        email VARCHAR(100)
                    )
                    """;
            st.execute(query1);
            st.execute(query2);
            System.out.println("Tables Created Successfully");
            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}