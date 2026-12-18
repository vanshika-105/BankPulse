
package com.bankpulse;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n===== BANKPULSE BANKING SYSTEM =====");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. List All Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();

                    bank.openAccount(name);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    int depositAccountNumber = scanner.nextInt();

                    Account depositAccount =
                            bank.findAccount(depositAccountNumber);

                    if (depositAccount != null) {

                        System.out.print("Enter deposit amount: ");
                        double depositAmount = scanner.nextDouble();

                        depositAccount.deposit(depositAmount);

                        System.out.println("Current Balance: "
                                + String.format("%.2f",
                                depositAccount.getBalance()));

                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    int withdrawAccountNumber = scanner.nextInt();

                    Account withdrawAccount =
                            bank.findAccount(withdrawAccountNumber);

                    if (withdrawAccount != null) {

                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = scanner.nextDouble();

                        withdrawAccount.withdraw(withdrawAmount);

                        System.out.println("Current Balance: "
                                + String.format("%.2f",
                                withdrawAccount.getBalance()));

                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    bank.listAccounts();
                    break;

                case 5:
                    System.out.println("Thank you for using BankPulse!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
