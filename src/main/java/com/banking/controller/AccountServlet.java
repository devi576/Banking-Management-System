
package com.banking.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.banking.model.Customer;
import com.banking.service.AccountService;

@WebServlet("/create-account")
public class AccountServlet extends HttpServlet {

    private AccountService accountService;

    @Override
    public void init() throws ServletException {
        accountService = new AccountService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("customer") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Customer customer =
                (Customer) session.getAttribute("customer");

        String accountType =
                request.getParameter("accountType");

        try {

            boolean result = accountService.createAccount(
                    customer.getCustomerId(),
                    accountType
            );

            if (result) {
                request.setAttribute(
                    "message",
                    "Your bank account was created successfully!"
                );
            } else {
                request.setAttribute(
                    "message",
                    "Account creation failed. Please try again."
                );
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("message", e.getMessage());

        } catch (Exception e) {

            getServletContext().log("Account creation failed", e);

            request.setAttribute(
                "message",
                "Something went wrong. Please try again."
            );
        }

        request.getRequestDispatcher("/account-result.jsp")
               .forward(request, response);
    }
}
