package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) && "admin123".equals(password)) {
            // Login success → forward to welcome page
            request.setAttribute("username", username);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/welcome");
            dispatcher.forward(request, response);
        } else {
            response.getWriter().println("Invalid username or password");
        }
    }
}
