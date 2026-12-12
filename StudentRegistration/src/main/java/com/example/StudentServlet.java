package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("studentName");
        String rollNumber = request.getParameter("rollNumber");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'><head><meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
            out.println("<title>Registration Result</title>");
            out.println("<style>");
            out.println("body{font-family:Arial,sans-serif;background:#f3f6fb;margin:0;padding:30px;}");
            out.println(".card{max-width:520px;margin:40px auto;background:white;padding:28px;border-radius:12px;box-shadow:0 4px 18px #0001;}");
            out.println("h1{color:#176b45;} .row{padding:10px 0;border-bottom:1px solid #eee;}");
            out.println("a{display:inline-block;margin-top:20px;background:#2457c5;color:white;padding:11px 16px;border-radius:6px;text-decoration:none;}");
            out.println("</style></head><body><main class='card'>");
            out.println("<h1>Registration Successful!</h1>");
            out.println("<p>Your submitted student details are:</p>");
            out.println("<div class='row'><strong>Name:</strong> " + escapeHtml(name) + "</div>");
            out.println("<div class='row'><strong>Roll Number:</strong> " + escapeHtml(rollNumber) + "</div>");
            out.println("<div class='row'><strong>Email:</strong> " + escapeHtml(email) + "</div>");
            out.println("<div class='row'><strong>Course:</strong> " + escapeHtml(course) + "</div>");
            out.println("<a href='index.html'>Register another student</a>");
            out.println("</main></body></html>");
        }
    }

    private String escapeHtml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
