package dao;

import db.DBConnection;
import java.sql.*;

public class OrderDao {

    public int createOrder(int customerId) {

        int orderId = -1;

        String sql = "INSERT INTO Orders(customer_id, order_date) VALUES(?, CURDATE())";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, customerId);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            System.out.println("Order Created Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }
    public void addOrderItem(int orderId, int productId, int quantity, double price) {

        String sql = "INSERT INTO Order_Items(order_id, product_id, quantity, price) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);

            ps.executeUpdate();

            System.out.println("Product Added to Order!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double calculateBill(int orderId) {

        double total = 0;

        String sql = "SELECT SUM(quantity * price) AS total FROM Order_Items WHERE order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    public void printInvoice(int orderId) {

        String sql = """
                SELECT p.product_name,
                       oi.quantity,
                       oi.price,
                       (oi.quantity * oi.price) AS total
                FROM Order_Items oi
                JOIN Products p
                ON oi.product_id = p.product_id
                WHERE oi.order_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== SMARTMART INVOICE ==========");

            while (rs.next()) {

                System.out.printf("%-20s %3d x %.2f = %.2f%n",
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDouble("total"));
            }

            System.out.println("--------------------------------------");
            System.out.println("Total Bill : $" + calculateBill(orderId));
            System.out.println("======================================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}