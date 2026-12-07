
package com.banking.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.banking.dao.AccountDAO;
import com.banking.dao.TransactionDAO;
import com.banking.model.Account;

public class AccountService {
	

public List<Account> getAccountsByCustomerId(int customerId)
        throws Exception {

    return accountDAO.getAccountsByCustomerId(customerId);
}
   
private TransactionDAO transactionDAO = new TransactionDAO();

    private AccountDAO accountDAO = new AccountDAO();

    public boolean createAccount(int customerId, String accountType)
            throws Exception {

        if (accountType == null ||
                (!accountType.equals("SAVINGS")
                && !accountType.equals("CURRENT"))) {

            throw new IllegalArgumentException(
                    "Invalid account type"
            );
        }

        Account account = new Account();

        account.setCustomerId(customerId);

        String accountNumber =
                "BANK" + UUID.randomUUID()
                .toString().replace("-", "")
                .substring(0, 12).toUpperCase();

        account.setAccountNumber(accountNumber);

        account.setAccountType(accountType);

        account.setBalance(BigDecimal.ZERO);

        account.setStatus("ACTIVE");

        return accountDAO.createAccount(account);
    }
    


public boolean depositAmount(int accountId, int customerId,
                             BigDecimal amount) throws Exception {

    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "Deposit amount must be greater than zero");
    }

    boolean isOwner = accountDAO.isAccountOwnedByCustomer(
            accountId, customerId);

    if (!isOwner) {
        return false;
    }

    boolean deposited = accountDAO.depositAmount(accountId, amount);

    if (deposited) {
        transactionDAO.saveTransaction(
                accountId, "DEPOSIT", amount);
    }

    return deposited;
}



public boolean withdrawAmount(int accountId, int customerId,
                              BigDecimal amount) throws Exception {

    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero");
    }

    boolean isOwner = accountDAO.isAccountOwnedByCustomer(
            accountId, customerId);

    if (!isOwner) {
        return false;
    }

    boolean withdrawn = accountDAO.withdrawAmount(accountId, amount);

    if (withdrawn) {
        transactionDAO.saveTransaction(
                accountId, "WITHDRAWAL", amount);
    }

    return withdrawn;
}



}
