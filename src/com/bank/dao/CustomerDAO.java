package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.connection.DBConnection;
import com.bank.model.Customer;

public class CustomerDAO {

    public void addCustomer(Customer customer) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO customers VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getAddress());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully...");
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewCustomers() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM customers";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------------");
                System.out.println("Customer ID : "
                        + rs.getInt("customer_id"));
                System.out.println("Name        : "
                        + rs.getString("customer_name"));
                System.out.println("Phone       : "
                        + rs.getString("phone"));
                System.out.println("Address     : "
                        + rs.getString("address"));
            }

            if (!found) {
                System.out.println("No Customers Found.");
            }

            System.out.println("----------------------------");

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void searchCustomer(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM customers WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("----------------------------");
                System.out.println("Customer ID : "
                        + rs.getInt("customer_id"));
                System.out.println("Name        : "
                        + rs.getString("customer_name"));
                System.out.println("Phone       : "
                        + rs.getString("phone"));
                System.out.println("Address     : "
                        + rs.getString("address"));
                System.out.println("----------------------------");

            } else {

                System.out.println("Customer Not Found.");
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateCustomer(Customer customer) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE customers SET customer_name=?, phone=?, address=? WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getAddress());
            ps.setInt(4, customer.getCustomerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully...");
            } else {
                System.out.println("Customer Not Found.");
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteCustomer(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM customers WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully...");
            } else {
                System.out.println("Customer Not Found.");
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}