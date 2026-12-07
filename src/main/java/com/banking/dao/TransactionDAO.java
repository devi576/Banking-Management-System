
package com.banking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.banking.util.DBConnection;

public class TransactionDAO {

    public boolean saveTransaction(int accountId,
                                   String transactionType,
                                   java.math.BigDecimal amount)
            throws Exception {

        String sql = "INSERT INTO transactions "
                   + "(account_id, transaction_type, amount) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ps.setString(2, transactionType);
            ps.setBigDecimal(3, amount);

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }
    
    

public java.util.List<com.banking.model.Transaction>
getTransactionsByAccountId(int accountId) throws Exception {

    java.util.List<com.banking.model.Transaction> transactions =
            new java.util.ArrayList<>();

    String sql = "SELECT * FROM transactions "
               + "WHERE account_id = ? "
               + "ORDER BY transaction_date DESC";

    try (java.sql.Connection con =
                 com.banking.util.DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, accountId);

        try (java.sql.ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                com.banking.model.Transaction transaction =
                        new com.banking.model.Transaction();

                transaction.setTransactionId(
                        rs.getInt("transaction_id"));

                transaction.setAccountId(
                        rs.getInt("account_id"));

                transaction.setTransactionType(
                        rs.getString("transaction_type"));

                transaction.setAmount(
                        rs.getBigDecimal("amount"));

                transaction.setTransactionDate(
                        rs.getTimestamp("transaction_date"));

                transactions.add(transaction);
            }
        }
    }

    return transactions;
}

}
