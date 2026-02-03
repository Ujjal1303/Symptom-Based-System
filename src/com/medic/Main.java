package com.medic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class Main {
	
	static void insert(String name, String gender, int age, String blood, float weight, float height, String address) {
		Connection c = Queris.con();
		PreparedStatement ps = null;
		String sql = "INSERT INTO users(name, gender, age, blood, weight, height, address) VALUES(?,?,?,?,?,?,?) ";
		try {
			ps = c.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, gender);
			ps.setInt(3, age);
			ps.setString(4, blood);
			ps.setFloat(5, weight);
			ps.setFloat(6, height);
			ps.setString(7, address);
			ps.execute();
			System.out.print("Inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	

    public static void main(String[] args) {
       //readData();
       //updateData("Tabin", "male", 22, "AB+", 68.5f, 69f, "hdghdfg");
       //readData();
    }
}

