
package com.banking.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.banking.service.CustomerService;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private CustomerService customerService;

    @Override
    public void init() throws ServletException {
        customerService = new CustomerService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        try {

            boolean result = customerService.registerCustomer(
                fullName, email, password, phone
            );

            if (result) {
                request.setAttribute(
                    "message",
                    "Registration successful! You can now log in."
                );
            } else {
                request.setAttribute(
                    "message",
                    "Registration failed. Please try again."
                );
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("message", e.getMessage());

        } catch (Exception e) {

            getServletContext().log("Customer registration failed", e);

            request.setAttribute(
                "message",
                "Registration failed. Please check your details or try again."
            );
        }

        request.getRequestDispatcher("/register.jsp")
               .forward(request, response);
    }
}
