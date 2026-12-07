
package com.banking.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.service.AccountService;

@WebServlet("/view-accounts")
public class ViewAccountsServlet extends HttpServlet {

    private AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            Customer customer = (Customer) session.getAttribute("customer");

            List<Account> accounts =
                    accountService.getAccountsByCustomerId(
                            customer.getCustomerId());

            request.setAttribute("accounts", accounts);

            request.getRequestDispatcher("/view-accounts.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to retrieve accounts", e);
        }
    }
}
