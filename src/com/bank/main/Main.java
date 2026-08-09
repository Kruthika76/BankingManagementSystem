package com.bank.main;

import java.util.Scanner;

import com.bank.dao.AccountDAO;
import com.bank.dao.CustomerDAO;
import com.bank.dao.TransactionDAO;
import com.bank.model.Account;
import com.bank.model.Customer;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        int mainChoice;

        do {

            System.out.println("\n======================================");
            System.out.println("       BANKING MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Account Management");
            System.out.println("3. Transaction Management");
            System.out.println("4. Exit");
            System.out.println("======================================");
            System.out.print("Enter Your Choice: ");

            mainChoice = sc.nextInt();

            switch (mainChoice) {

            case 1:

                int customerChoice;

                do {

                    System.out.println("\n======================================");
                    System.out.println("        CUSTOMER MANAGEMENT");
                    System.out.println("======================================");
                    System.out.println("1. Add Customer");
                    System.out.println("2. View Customers");
                    System.out.println("3. Search Customer");
                    System.out.println("4. Update Customer");
                    System.out.println("5. Delete Customer");
                    System.out.println("6. Back");
                    System.out.println("======================================");
                    System.out.print("Enter Your Choice: ");

                    customerChoice = sc.nextInt();

                    switch (customerChoice) {

                    case 1:

                        Customer customer = new Customer();

                        System.out.print("Enter Customer ID: ");
                        customer.setCustomerId(sc.nextInt());

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        customer.setCustomerName(sc.nextLine());

                        System.out.print("Enter Phone: ");
                        customer.setPhone(sc.nextLine());

                        System.out.print("Enter Address: ");
                        customer.setAddress(sc.nextLine());

                        customerDAO.addCustomer(customer);

                        break;

                    case 2:

                        System.out.println("\n========== CUSTOMER DETAILS ==========");

                        customerDAO.viewCustomers();

                        break;

                    case 3:

                        System.out.print("Enter Customer ID: ");
                        int searchId = sc.nextInt();

                        System.out.println("\n========== CUSTOMER DETAILS ==========");

                        customerDAO.searchCustomer(searchId);

                        break;

                    case 4:

                        Customer updateCustomer = new Customer();

                        System.out.print("Enter Customer ID: ");
                        updateCustomer.setCustomerId(sc.nextInt());

                        sc.nextLine();

                        System.out.print("Enter New Customer Name: ");
                        updateCustomer.setCustomerName(sc.nextLine());

                        System.out.print("Enter New Phone: ");
                        updateCustomer.setPhone(sc.nextLine());

                        System.out.print("Enter New Address: ");
                        updateCustomer.setAddress(sc.nextLine());

                        customerDAO.updateCustomer(updateCustomer);

                        break;

                    case 5:

                        System.out.print("Enter Customer ID: ");
                        int deleteId = sc.nextInt();

                        customerDAO.deleteCustomer(deleteId);

                        break;

                    case 6:

                        System.out.println("Returning to Main Menu...");

                        break;

                    default:

                        System.out.println("Invalid Choice! Please try again.");

                    }

                } while (customerChoice != 6);

                break;

            case 2:

                int accountChoice;

                do {

                    System.out.println("\n======================================");
                    System.out.println("         ACCOUNT MANAGEMENT");
                    System.out.println("======================================");
                    System.out.println("1. Create Account");
                    System.out.println("2. Deposit Money");
                    System.out.println("3. Withdraw Money");
                    System.out.println("4. View Account");
                    System.out.println("5. Back");
                    System.out.println("======================================");
                    System.out.print("Enter Your Choice: ");

                    accountChoice = sc.nextInt();

                    switch (accountChoice) {

                    case 1:

                        Account account = new Account();

                        System.out.print("Enter Account Number: ");
                        account.setAccountNo(sc.nextInt());

                        System.out.print("Enter Customer ID: ");
                        account.setCustomerId(sc.nextInt());

                        sc.nextLine();

                        System.out.print("Enter Account Type: ");
                        account.setAccountType(sc.nextLine());

                        System.out.print("Enter Initial Balance: ");
                        account.setBalance(sc.nextDouble());

                        accountDAO.createAccount(account);

                        break;

                    case 2:

                        System.out.print("Enter Account Number: ");
                        int depositAccount = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double depositAmount = sc.nextDouble();

                        accountDAO.depositMoney(
                                depositAccount,
                                depositAmount
                        );

                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        int withdrawAccount = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        accountDAO.withdrawMoney(
                                withdrawAccount,
                                withdrawAmount
                        );

                        break;

                    case 4:

                        System.out.print("Enter Account Number: ");
                        int viewAccount = sc.nextInt();

                        System.out.println("\n========== ACCOUNT DETAILS ==========");

                        accountDAO.viewAccount(viewAccount);

                        break;

                    case 5:

                        System.out.println("Returning to Main Menu...");

                        break;

                    default:

                        System.out.println("Invalid Choice! Please try again.");

                    }

                } while (accountChoice != 5);

                break;

            case 3:

                int transactionChoice;

                do {

                    System.out.println("\n======================================");
                    System.out.println("      TRANSACTION MANAGEMENT");
                    System.out.println("======================================");
                    System.out.println("1. Fund Transfer");
                    System.out.println("2. Transaction History");
                    System.out.println("3. Back");
                    System.out.println("======================================");
                    System.out.print("Enter Your Choice: ");

                    transactionChoice = sc.nextInt();

                    switch (transactionChoice) {

                    case 1:

                        System.out.print("Enter From Account: ");
                        int fromAccount = sc.nextInt();

                        System.out.print("Enter To Account: ");
                        int toAccount = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double transferAmount = sc.nextDouble();

                        transactionDAO.fundTransfer(
                                fromAccount,
                                toAccount,
                                transferAmount
                        );

                        break;

                    case 2:

                        System.out.println("\n========== TRANSACTION HISTORY ==========");

                        transactionDAO.viewTransactions();

                        break;

                    case 3:

                        System.out.println("Returning to Main Menu...");

                        break;

                    default:

                        System.out.println("Invalid Choice! Please try again.");

                    }

                } while (transactionChoice != 3);

                break;

            case 4:

                System.out.println("\nThank You for using Banking Management System!");

                break;

            default:

                System.out.println("Invalid Choice! Please try again.");

            }

        } while (mainChoice != 4);

        sc.close();
    }
}