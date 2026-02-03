package com.medic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Queris {
	
	public static Connection con() {
		Connection c = null;
		try {
			Class.forName("org.sqlite.JDBC");
			c = DriverManager.getConnection("jdbc:sqlite:medic.db");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}

}
