package dao;

import db.DBConnection;
import java.sql.*;
import model.customer;

public class CustomerDao {

    public void addCustomer(customer customer) {

        String sql = "INSERT INTO Customers(customer_name, phone, email, city) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());

            ps.executeUpdate();
            System.out.println("Customer Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCustomer(customer customer) {

        String sql = "UPDATE Customers SET customer_name=?, phone=?, email=?, city=? WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());
            ps.setInt(5, customer.getCustomerId());

            ps.executeUpdate();
            System.out.println("Customer Updated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCustomer(int id) {

        String sql = "DELETE FROM Customers WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Customer Deleted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchCustomer(int id) {

        String sql = "SELECT * FROM Customers WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID : " + rs.getInt("customer_id"));
                System.out.println("Name : " + rs.getString("customer_name"));
                System.out.println("Phone : " + rs.getString("phone"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("City : " + rs.getString("city"));

            } else {
                System.out.println("Customer Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllCustomers() {

        String sql = "SELECT * FROM Customers";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("---------------------------");
                System.out.println("ID : " + rs.getInt("customer_id"));
                System.out.println("Name : " + rs.getString("customer_name"));
                System.out.println("Phone : " + rs.getString("phone"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("City : " + rs.getString("city"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}