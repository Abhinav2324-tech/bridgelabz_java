/*
 * Handles the basic servlet demonstration request.
 */
package com.bridgelabz.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle the GET request and prepare the text or view returned to the browser.
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print("""
                <!doctype html>
                <html lang="en">
                <head><meta charset="UTF-8"><title>Hello from BridgeLabz</title></head>
                <body><main><h1>Hello from BridgeLabz</h1><p>My first servlet</p></main></body>
                </html>
                """);
    }
}
