
package com.bankpulse;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();

    private int nextAccountNumber = 1001;

    public Account openAccount(String holderName) {

        Account account = new Account(nextAccountNumber, holderName);

        accounts.add(account);

        nextAccountNumber++;

        System.out.println("Account opened successfully!");
        System.out.println("Your Account Number is: " + account.getAccountNumber());

        return account;
    }

    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public void listAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("\n===== All Bank Accounts =====");

        for (Account account : accounts) {
            account.displayAccount();
            System.out.println("----------------------");
        }
    }
}
