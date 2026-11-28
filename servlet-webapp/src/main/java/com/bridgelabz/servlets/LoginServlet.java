package com.bridgelabz.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({"/LoginServlet", "/login.html"})
public class LoginServlet extends HttpServlet {
    private static final String DEMO_NAME = "Narayan";
    private static final String DEMO_PASSWORD = "BridgeLabz1!";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-store");
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");
        String name = request.getParameter("user");
        String password = request.getParameter("pwd");
        if (!RegistrationRules.validName(name)) {
            showError(request, response, HttpServletResponse.SC_BAD_REQUEST, RegistrationRules.NAME_MESSAGE);
            return;
        }
        if (!RegistrationRules.validPassword(password)) {
            showError(request, response, HttpServletResponse.SC_BAD_REQUEST, RegistrationRules.PASSWORD_MESSAGE);
            return;
        }
        if (!DEMO_NAME.equals(name) || !DEMO_PASSWORD.equals(password)) {
            showError(request, response, HttpServletResponse.SC_UNAUTHORIZED,
                    "The name or password is incorrect.");
            return;
        }

        request.setAttribute("displayName", DEMO_NAME);
        request.getRequestDispatcher("/WEB-INF/LoginSuccess.jsp").forward(request, response);
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, int status, String message)
            throws ServletException, IOException {
        response.setStatus(status);
        request.setAttribute("errorMessage", message);
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }
}
