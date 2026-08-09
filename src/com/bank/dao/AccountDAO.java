package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.connection.DBConnection;
import com.bank.model.Account;

public class AccountDAO {

    public void createAccount(Account account) {

        String query = "INSERT INTO accounts VALUES(?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            if (account.getBalance() < 0) {
                System.out.println("Initial balance cannot be negative.");
                con.close();
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, account.getAccountNo());
            ps.setInt(2, account.getCustomerId());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Created Successfully...");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void depositMoney(int accountNo, double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }

        String query =
                "UPDATE accounts SET balance = balance + ? WHERE account_no=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accountNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Amount Deposited Successfully...");
            } else {
                System.out.println("Account Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void withdrawMoney(int accountNo, double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than 0.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String checkQuery =
                    "SELECT balance FROM accounts WHERE account_no=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkQuery);

            checkPs.setInt(1, accountNo);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                double balance = rs.getDouble("balance");

                if (balance >= amount) {

                    String updateQuery =
                            "UPDATE accounts SET balance = balance - ? WHERE account_no=?";

                    PreparedStatement ps =
                            con.prepareStatement(updateQuery);

                    ps.setDouble(1, amount);
                    ps.setInt(2, accountNo);

                    ps.executeUpdate();

                    System.out.println("Amount Withdrawn Successfully...");

                } else {

                    System.out.println("Insufficient Balance.");
                }

            } else {

                System.out.println("Account Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAccount(int accountNo) {

        String query =
                "SELECT * FROM accounts WHERE account_no=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, accountNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("----------------------------------");
                System.out.println("Account No   : "
                        + rs.getInt("account_no"));

                System.out.println("Customer ID  : "
                        + rs.getInt("customer_id"));

                System.out.println("Account Type : "
                        + rs.getString("account_type"));

                System.out.println("Balance      : ₹"
                        + rs.getDouble("balance"));

                System.out.println("----------------------------------");

            } else {

                System.out.println("Account Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}