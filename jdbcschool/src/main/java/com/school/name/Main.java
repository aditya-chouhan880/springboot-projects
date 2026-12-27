package com.school.name;

import com.school.config.DBConnection;

public class Main {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		DBConnection dbconnection = new DBConnection();
		dbconnection.getConnection();

	}

}
