package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

import com.bank.connection.DBConnection;

public class TransactionDAO {

    public void fundTransfer(int fromAccount, int toAccount, double amount) {

        if (amount <= 0) {
            System.out.println("Transfer amount must be greater than 0.");
            return;
        }

        if (fromAccount == toAccount) {
            System.out.println("Source and destination accounts cannot be the same.");
            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            String checkQuery =
                    "SELECT balance FROM accounts WHERE account_no=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkQuery);

            checkPs.setInt(1, fromAccount);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println("Source Account Not Found.");
                con.rollback();
                con.setAutoCommit(true);
                con.close();
                return;
            }

            double balance = rs.getDouble("balance");

            if (balance < amount) {

                System.out.println("Insufficient Balance.");
                con.rollback();
                con.setAutoCommit(true);
                con.close();
                return;
            }

            String destinationQuery =
                    "SELECT account_no FROM accounts WHERE account_no=?";

            PreparedStatement destinationPs =
                    con.prepareStatement(destinationQuery);

            destinationPs.setInt(1, toAccount);

            ResultSet destinationRs =
                    destinationPs.executeQuery();

            if (!destinationRs.next()) {

                System.out.println("Destination Account Not Found.");
                con.rollback();
                con.setAutoCommit(true);
                con.close();
                return;
            }

            String debitQuery =
                    "UPDATE accounts SET balance=balance-? WHERE account_no=?";

            PreparedStatement debitPs =
                    con.prepareStatement(debitQuery);

            debitPs.setDouble(1, amount);
            debitPs.setInt(2, fromAccount);

            debitPs.executeUpdate();

            String creditQuery =
                    "UPDATE accounts SET balance=balance+? WHERE account_no=?";

            PreparedStatement creditPs =
                    con.prepareStatement(creditQuery);

            creditPs.setDouble(1, amount);
            creditPs.setInt(2, toAccount);

            creditPs.executeUpdate();

            int transactionId1 = getNextTransactionId(con);
            int transactionId2 = transactionId1 + 1;

            String transactionQuery =
                    "INSERT INTO transactions VALUES(?,?,?,?,?)";

            PreparedStatement transactionPs =
                    con.prepareStatement(transactionQuery);

            transactionPs.setInt(1, transactionId1);
            transactionPs.setInt(2, fromAccount);
            transactionPs.setString(3, "Transfer Sent");
            transactionPs.setDouble(4, amount);
            transactionPs.setDate(
                    5,
                    new Date(System.currentTimeMillis())
            );

            transactionPs.executeUpdate();

            transactionPs.setInt(1, transactionId2);
            transactionPs.setInt(2, toAccount);
            transactionPs.setString(3, "Transfer Received");
            transactionPs.setDouble(4, amount);
            transactionPs.setDate(
                    5,
                    new Date(System.currentTimeMillis())
            );

            transactionPs.executeUpdate();

            con.commit();

            System.out.println("Fund Transfer Successful.");
            System.out.println("Transaction Recorded Successfully.");

            con.setAutoCommit(true);
            con.close();

        } catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (Exception ex) {
                System.out.println("Rollback Error: " + ex.getMessage());
            }

            System.out.println("Transaction Failed.");
            System.out.println("Error: " + e.getMessage());
        }
    }

    private int getNextTransactionId(Connection con) {

        int nextId = 1;

        try {

            String query =
                    "SELECT MAX(transaction_id) FROM transactions";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }

        } catch (Exception e) {

            System.out.println(
                    "Transaction ID Error: "
                    + e.getMessage()
            );
        }

        return nextId;
    }

    public void viewTransactions() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM transactions";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------------------");

                System.out.println(
                        "Transaction ID : "
                        + rs.getInt("transaction_id")
                );

                System.out.println(
                        "Account No     : "
                        + rs.getInt("account_no")
                );

                System.out.println(
                        "Type           : "
                        + rs.getString("transaction_type")
                );

                System.out.println(
                        "Amount         : ₹"
                        + rs.getDouble("amount")
                );

                System.out.println(
                        "Date           : "
                        + rs.getDate("transaction_date")
                );
            }

            if (!found) {
                System.out.println("No Transactions Found.");
            }

            System.out.println("----------------------------------");

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    public void addTransaction(
            int transactionId,
            int accountNo,
            String type,
            double amount) {

        if (amount <= 0) {
            System.out.println(
                    "Transaction amount must be greater than 0."
            );
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO transactions VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, transactionId);
            ps.setInt(2, accountNo);
            ps.setString(3, type);
            ps.setDouble(4, amount);

            ps.setDate(
                    5,
                    new Date(System.currentTimeMillis())
            );

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Transaction Recorded Successfully..."
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}