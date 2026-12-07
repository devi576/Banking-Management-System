
package com.banking.controller;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.banking.model.Customer;
import com.banking.service.AccountService;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

    private AccountService accountService = new AccountService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            Customer customer =
                    (Customer) session.getAttribute("customer");

            int accountId = Integer.parseInt(
                    request.getParameter("accountId"));

            BigDecimal amount = new BigDecimal(
                    request.getParameter("amount"));

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                request.setAttribute("message",
                        "Deposit amount must be greater than zero.");
            } else {
                boolean success = accountService.depositAmount(
                        accountId, customer.getCustomerId(), amount);

                request.setAttribute("message",
                        success ? "Money deposited successfully!"
                                : "Deposit failed. Check your account.");
            }

        } catch (NumberFormatException e) {
            request.setAttribute("message", "Please enter valid account details.");
        } catch (Exception e) {
            throw new ServletException("Unable to process deposit", e);
        }

        request.getRequestDispatcher("/deposit-result.jsp")
               .forward(request, response);
    }
}
