package com.store;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products";

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            out.println("""
                    <!DOCTYPE html>
                    <html>
                    <head>

                        <title>Products</title>

                        <link rel='stylesheet' href='css/style.css'>

                    </head>
                    <body>

                    <h1 class='title'>Fresh Grocery Products</h1>

                    <div class='products'>
                    """);

            while (rs.next()) {

                out.println("""
                        <div class='card'>

                            <img src='""" + rs.getString("image") + """'>

                            <h3>""" + rs.getString("name") + """</h3>

                            <p>₹ """ + rs.getDouble("price") + """</p>

                            <button>Add To Cart</button>

                        </div>
                        """);
            }

            out.println("""
                    </div>

                    </body>
                    </html>
                    """);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
