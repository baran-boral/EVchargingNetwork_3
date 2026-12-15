package org.example;

import java.util.Locale;

/**
 * A Customer Account belongs to one Customer and holds the Customer data and the Prepaid Balance.
 * A new Customer Account starts with a Prepaid Balance of 0.00 EUR.
 */
public class CustomerAccount {

    private final String customerId;
    private final String name;
    private final String email;
    private double prepaidBalance;

    public CustomerAccount(String customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.prepaidBalance = 0.00;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getPrepaidBalance() {
        return prepaidBalance;
    }

    @Override
    public String toString() {
        return "Customer Account " + customerId
                + " | Name: " + name
                + " | Email: " + email
                + " | Prepaid Balance: " + String.format(Locale.ROOT, "%.2f", prepaidBalance) + " EUR";
    }
}
