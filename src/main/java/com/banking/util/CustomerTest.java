
package com.banking.util;

import com.banking.service.CustomerService;

public class CustomerTest {

    public static void main(String[] args) {

        CustomerService service = new CustomerService();

        try {

            boolean result = service.registerCustomer(
                "Devi",
                "devi@gmail.com",
                "Devi@12345",
                "9876543210"
            );

            if (result) {
                System.out.println("Customer Registered Successfully!");
            } else {
                System.out.println("Registration Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
