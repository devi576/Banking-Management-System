
package com.banking.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.service.TransactionService;
import com.banking.service.AccountService;
import com.banking.model.Account;

@WebServlet("/transactions")
public class TransactionHistoryServlet extends HttpServlet {

    private TransactionService transactionService =
            new TransactionService();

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
            Customer customer =
                    (Customer) session.getAttribute("customer");

            List<Account> accounts =
                    accountService.getAccountsByCustomerId(
                            customer.getCustomerId());

            List<Transaction> allTransactions =
                    new java.util.ArrayList<>();

            for (Account account : accounts) {
                List<Transaction> transactions =
                        transactionService.getTransactionsByAccountId(
                                account.getAccountId());

                allTransactions.addAll(transactions);
            }

            allTransactions.sort((a, b) ->
                    b.getTransactionDate().compareTo(
                            a.getTransactionDate()));

            request.setAttribute("transactions", allTransactions);

            request.getRequestDispatcher("/transactions.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to retrieve transaction history", e);
        }
    }
}
