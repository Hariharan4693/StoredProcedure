package com.jdbc.ass;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallStoredProcedure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentpro";
		String username = "root";
		String password = "Hardik@2003";
		
		try {
			Connection conn = DriverManager.getConnection(url,username,password);
			
			CallableStatement cs = conn.prepareCall("{call addStudent(?,?,?)}");
			
            cs.setInt(1, 101);
            cs.setString(2, "Hari");
            cs.setInt(3, 85);

            
            cs.execute();

            System.out.println("Student record inserted successfully!");

            
            cs.close();
            conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
