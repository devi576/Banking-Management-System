
package com.banking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.banking.model.Account;
import com.banking.util.DBConnection;

public class AccountDAO {

    public boolean createAccount(Account account) throws Exception {

        String sql = "INSERT INTO accounts "
                   + "(customer_id, account_number, account_type, balance, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, account.getCustomerId());
            ps.setString(2, account.getAccountNumber());
            ps.setString(3, account.getAccountType());
            ps.setBigDecimal(4, account.getBalance());
            ps.setString(5, account.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (java.sql.ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        account.setAccountId(rs.getInt(1));
                    }
                }
                return true;
            }
        }

        return false;
    }
    

public List<Account> getAccountsByCustomerId(int customerId)
        throws Exception {

    List<Account> accounts = new ArrayList<>();

    String sql = "SELECT * FROM accounts WHERE customer_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, customerId);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Account account = new Account();

                account.setAccountId(rs.getInt("account_id"));
                account.setCustomerId(rs.getInt("customer_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setAccountType(rs.getString("account_type"));
                account.setBalance(rs.getBigDecimal("balance"));
                account.setStatus(rs.getString("status"));

                accounts.add(account);
            }
        }
    }

    return accounts;
}


public boolean depositAmount(int accountId, java.math.BigDecimal amount)
        throws Exception {

    String sql = "UPDATE accounts SET balance = balance + ? "
               + "WHERE account_id = ? AND status = 'ACTIVE'";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, amount);
        ps.setInt(2, accountId);

        int rows = ps.executeUpdate();

        return rows > 0;
    }
}



public boolean isAccountOwnedByCustomer(int accountId, int customerId)
        throws Exception {

    String sql = "SELECT account_id FROM accounts "
               + "WHERE account_id = ? AND customer_id = ? "
               + "AND status = 'ACTIVE'";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, accountId);
        ps.setInt(2, customerId);

        try (ResultSet rs = ps.executeQuery()) {
            return rs.next();
        }
    }
}


public boolean withdrawAmount(int accountId,
                              java.math.BigDecimal amount)
        throws Exception {

    String sql = "UPDATE accounts "
               + "SET balance = balance - ? "
               + "WHERE account_id = ? "
               + "AND status = 'ACTIVE' "
               + "AND balance >= ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, amount);
        ps.setInt(2, accountId);
        ps.setBigDecimal(3, amount);

        int rows = ps.executeUpdate();

        return rows > 0;
    }
}


}
