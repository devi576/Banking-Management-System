
package com.banking.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.banking.model.Customer;
import com.banking.service.CustomerService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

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

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Customer customer =
                    customerService.loginCustomer(email, password);

            if (customer != null) {

                HttpSession session = request.getSession();
                session.setAttribute("customer", customer);

                response.sendRedirect(
                    request.getContextPath() + "/dashboard.jsp"
                );

            } else {

                request.setAttribute(
                    "message",
                    "Invalid email or password."
                );

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {

            getServletContext().log("Customer login failed", e);

            request.setAttribute(
                "message",
                "Something went wrong. Please try again."
            );

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
