package com.inventory;

import com.inventory.model.Product;
import com.inventory.dao.ProductDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {

            System.out.println("\n===== IIINVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.println();

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Id: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter product name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        Product p = new Product(id, name, price, quantity);

                        dao.addProduct(p);
                        break;

                    case 2:
                        System.out.println("\nProducts in Inventory:");
                        dao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter product ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter new price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter new quantity: ");
                        int newQuantity = sc.nextInt();

                        dao.updateProduct(updateId, newPrice, newQuantity);
                        break;

                    case 4:
                        System.out.print("Enter product ID: ");
                        int deleteId = sc.nextInt();

                        dao.deleteProduct(deleteId);
                        break;

                    case 5:
                        System.out.println("Application closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }
}