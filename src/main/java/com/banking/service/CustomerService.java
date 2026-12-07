
package com.banking.service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.regex.Pattern;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import com.banking.dao.CustomerDAO;
import com.banking.model.Customer;

public class CustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();

    public boolean registerCustomer(
            String fullName,
            String email,
            String password,
            String phone) throws Exception {

        // 1. Validate customer details

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (email == null ||
            !Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email)) {
            throw new IllegalArgumentException("Invalid email address");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters");
        }

        // 2. Create customer object

        Customer customer = new Customer();

        customer.setFullName(fullName);
        customer.setEmail(email);
        customer.setPhone(phone);

        // 3. Hash password before storing it

        customer.setPasswordHash(hashPassword(password));

        // 4. Save customer using DAO

        return customerDAO.saveCustomer(customer);
    }
  
    

public Customer loginCustomer(String email, String password)
        throws Exception {

    if (email == null || email.trim().isEmpty()
            || password == null || password.isEmpty()) {
        return null;
    }

    CustomerDAO customerDAO = new CustomerDAO();

    Customer customer = customerDAO.findByEmail(email.trim());

    if (customer == null) {
        return null;
    }

    boolean passwordValid =
            verifyPassword(password, customer.getPasswordHash());

    if (passwordValid) {
        return customer;
    }

    return null;
}

    

private boolean verifyPassword(String password, String storedHash)
        throws Exception {

    // Split the stored hash into three parts
    String[] parts = storedHash.split(":");

    int iterations = Integer.parseInt(parts[0]);

    byte[] salt = Base64.getDecoder().decode(parts[1]);

    byte[] expectedHash = Base64.getDecoder().decode(parts[2]);

    // Generate a hash using the entered password and stored salt
    PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            iterations,
            expectedHash.length * 8
    );

    SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

    byte[] actualHash = factory.generateSecret(spec).getEncoded();

    spec.clearPassword();

    // Compare both hashes safely
    return java.security.MessageDigest.isEqual(
            expectedHash, actualHash
    );
}

    
    private String hashPassword(String password) throws Exception {

        int iterations = 210000;
        byte[] salt = new byte[16];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                iterations,
                256
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return iterations + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }
}
