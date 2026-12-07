
package com.banking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.banking.model.Customer;
import com.banking.util.DBConnection;

public class CustomerDAO {

    public boolean saveCustomer(Customer customer) throws Exception {

        String sql = "INSERT INTO customers "
                + "(full_name, email, password_hash, phone) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, customer.getFullName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPasswordHash());
            ps.setString(4, customer.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        customer.setCustomerId(rs.getInt(1));
                    }
                }

                return true;
            }
        }

        return false;
    }

public Customer findByEmail(String email) throws Exception {

    String sql = "SELECT * FROM customers WHERE email = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                Customer customer = new Customer();

                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setFullName(rs.getString("full_name"));
                customer.setEmail(rs.getString("email"));
                customer.setPasswordHash(rs.getString("password_hash"));
                customer.setPhone(rs.getString("phone"));

                return customer;
            }
        }
    }

    return null;
}

}
