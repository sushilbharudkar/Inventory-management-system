package com.inventory.dao;

import com.inventory.model.Product;
import com.inventory.util.JDBC_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {

    public void addProduct(Product p) throws SQLException {

        String sql = "INSERT INTO products(id, name, price, quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = JDBC_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());

            ps.executeUpdate();

            System.out.println("Product added successfully!");
        }
    }

    public void viewProducts() throws SQLException {

        String sql = "SELECT * FROM products";

        try (Connection con = JDBC_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Quantity: " + rs.getInt("quantity"));

                System.out.println("----------------------");
            }

            if (!found) {
            System.out.println("No products found in inventory!"); 
            }
        }
    }

    public void updateProduct(int id, double price, int quantity)
            throws SQLException {

        String sql = "UPDATE products SET price = ?, quantity = ? WHERE id = ?";

        try (Connection con = JDBC_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, quantity);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }
        }
    }

    public void deleteProduct(int id) throws SQLException {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection con = JDBC_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }
        }
    }
}