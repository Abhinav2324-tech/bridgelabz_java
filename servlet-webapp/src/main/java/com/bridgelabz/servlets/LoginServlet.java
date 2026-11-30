/*
 * Processes login requests and selects the result view according to the
 * account check.
 */
package com.bridgelabz.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({"/LoginServlet", "/login.html"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Handle the GET request and prepare the text or view returned to the browser.
        response.setHeader("Cache-Control", "no-store");
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Read the fields submitted by the form before selecting a response.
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
        if (!AccountStore.INSTANCE.matches(name, password)) {
            showError(request, response, HttpServletResponse.SC_UNAUTHORIZED,
                    "The name or password is incorrect.");
            return;
        }

        request.setAttribute("displayName", name.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;"));
        request.getRequestDispatcher("/WEB-INF/LoginSuccess.jsp").forward(request, response);
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, int status, String message)
            throws ServletException, IOException {
        // Set the error status and message before forwarding back to the form.
        response.setStatus(status);
        request.setAttribute("errorMessage", message);
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }
}
