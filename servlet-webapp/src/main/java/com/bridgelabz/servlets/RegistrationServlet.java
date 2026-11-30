/*
 * Displays the registration form and handles submitted account details.
 */
package com.bridgelabz.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Handle the GET request and prepare the text or view returned to the browser.
        response.setHeader("Cache-Control", "no-store");
        request.getRequestDispatcher("/WEB-INF/register.jsp").forward(request, response);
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
        if (!AccountStore.INSTANCE.register(name, password)) {
            showError(request, response, HttpServletResponse.SC_CONFLICT, "An account already uses that name.");
            return;
        }

        response.setStatus(HttpServletResponse.SC_SEE_OTHER);
        response.setHeader("Location", request.getContextPath() + "/login.html?registered=1");
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, int status, String message)
            throws ServletException, IOException {
        // Set the error status and message before forwarding back to the form.
        response.setStatus(status);
        request.setAttribute("errorMessage", message);
        request.getRequestDispatcher("/WEB-INF/register.jsp").forward(request, response);
    }
}
