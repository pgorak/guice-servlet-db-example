package com.example;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@Singleton
public class EmployeeServlet extends HttpServlet {
    @Inject
    private final EmployeeService employeeService;

    @Inject
    public EmployeeServlet(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain");
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().println(employeeService.update());
    }
}