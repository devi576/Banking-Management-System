
package com.banking.service;

import java.util.List;

import com.banking.dao.TransactionDAO;
import com.banking.model.Transaction;

public class TransactionService {

    private TransactionDAO transactionDAO = new TransactionDAO();

    public List<Transaction> getTransactionsByAccountId(int accountId)
            throws Exception {

        return transactionDAO.getTransactionsByAccountId(accountId);
    }
}
