package com.inventory.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class JDBC_Connection {

	public static Connection getConnection() throws SQLException {


		String url = "jdbc:mysql://localhost:3306/inventory_db";
		String username = "root";
		String password = "Sushil@1013";

		return DriverManager.getConnection(url, username, password);
    }
}
