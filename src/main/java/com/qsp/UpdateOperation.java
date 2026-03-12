package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateOperation {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Connection Created");
			Connection connection = DriverManager
					.getConnection("jdbc:postgresql://localhost:5432/school","postgres","root");
			System.out.println("Established Connection");
			Statement s = connection.createStatement();
			System.out.println("Statement Created");
			String sql = "UPDATE student SET AGE = 21 WHERE name = 'Smith'";
			s.execute(sql);
			System.out.println("Query Executed");
			connection.close();
			System.out.println("Connection closed");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
