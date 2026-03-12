package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ThirdStep {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Connection Created");
			Connection connection = DriverManager
					.getConnection("jdbc:postgresql://localhost:5432/school","postgres","root");
			System.out.println("Established Connection");
			Statement s = connection.createStatement();
			System.out.println("Statement Created");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
