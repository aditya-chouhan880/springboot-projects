package com.school.config;

import io.github.cdimascio.dotenv.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBConnection {

	private static final Dotenv dotenv = Dotenv.configure().directory("./").ignoreIfMissing().load();
	
	Connection connection = null;

	String connectionURL = "jdbc:postgresql://"+dotenv.get("DB_HOST")+":"+dotenv.get("DB_PORT")+"/"+dotenv.get("DB_NAME");
	
	public void getConnection() {
		
		try {
			connection = DriverManager.getConnection(connectionURL, dotenv.get("DB_USERNAME"), dotenv.get("DB_PASSWORD"));
			
			Statement statement = connection.createStatement();
			
			ResultSet resultSet = statement.executeQuery("SELECT current_database(), current_user, version()");
			
			if(resultSet.next()) {
				System.out.println("Database Connected Successfully");
				System.out.println("Database"+resultSet.getString(1));
				System.out.println("User"+resultSet.getString(2));
				System.out.println("Version"+resultSet.getString(3));

			}

			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void closeConnection() {
		try {
			connection.close();
			System.out.println("Database Connection closed");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
}