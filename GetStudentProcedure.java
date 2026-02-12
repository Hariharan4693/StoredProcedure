package com.jdbc.ass;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class GetStudentProcedure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentpro";
		String username = "root";
		String pwd = "Hardik@2003";
		
		try {
			Connection conn = DriverManager.getConnection(url,username,pwd);
			
			CallableStatement cs = conn.prepareCall("{call getStudentById(?)}");
			
			cs.setInt(1, 101);
			
			ResultSet rs = cs.executeQuery();
			
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int marks = rs.getInt("marks");
				
                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Marks: " + marks);
			}
			
			rs.close();
			cs.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
