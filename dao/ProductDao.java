package dao;

import db.DBConnection;
import java.sql.*;
import model.Product;

public class ProductDao{

    public void addProduct(Product product) {

        String sql = "INSERT INTO Products(product_name, category, price, stock) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateProduct(Product product) {

        String sql = "UPDATE Products SET product_name=?, category=?, price=?, stock=? WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getProductId());

            ps.executeUpdate();

            System.out.println("Product Updated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteProduct(int id) {

        String sql = "DELETE FROM Products WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product Deleted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchProduct(int id) {

        String sql = "SELECT * FROM Products WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID : " + rs.getInt("product_id"));
                System.out.println("Name : " + rs.getString("product_name"));
                System.out.println("Category : " + rs.getString("category"));
                System.out.println("Price : " + rs.getDouble("price"));
                System.out.println("Stock : " + rs.getInt("stock"));

            } else {

                System.out.println("Product Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllProducts() {

        String sql = "SELECT * FROM Products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("---------------------------");
                System.out.println("ID : " + rs.getInt("product_id"));
                System.out.println("Name : " + rs.getString("product_name"));
                System.out.println("Category : " + rs.getString("category"));
                System.out.println("Price : $" + rs.getDouble("price"));
                System.out.println("Stock : " + rs.getInt("stock"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}