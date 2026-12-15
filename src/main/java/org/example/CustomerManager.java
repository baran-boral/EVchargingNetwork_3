package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Management class for Customer Accounts (Part 1: create and read).
 */
public class CustomerManager {

    private final List<CustomerAccount> customerAccounts = new ArrayList<>();

    /**
     * US14 Create Customer Account
     */
    public CustomerAccount createCustomerAccount(String customerId, String name, String email) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("The Customer ID must not be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The Customer name must not be empty.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("The Customer email must not be empty.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("The email " + email + " is not valid.");
        }
        if (getCustomerAccountById(customerId) != null) {
            throw new IllegalArgumentException("The Customer Account " + customerId + " already exists.");
        }
        CustomerAccount customerAccount = new CustomerAccount(customerId, name, email);
        customerAccounts.add(customerAccount);
        return customerAccount;
    }

    /**
     * US15 View Customer Account
     */
    public CustomerAccount readCustomerAccount(String customerId) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("The Customer ID must not be empty.");
        }
        CustomerAccount customerAccount = getCustomerAccountById(customerId);
        if (customerAccount == null) {
            throw new IllegalArgumentException("The Customer Account " + customerId + " does not exist.");
        }
        return customerAccount;
    }

    public List<CustomerAccount> getCustomerAccounts() {
        return customerAccounts;
    }

    public CustomerAccount getCustomerAccountById(String customerId) {
        for (CustomerAccount customerAccount : customerAccounts) {
            if (customerAccount.getCustomerId().equals(customerId)) {
                return customerAccount;
            }
        }
        return null;
    }
}
