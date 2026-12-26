package com.student;

import java.sql.Connection;
//import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DisplayStudents {

	public static void main(String[] args) {
		String sql = "select * from student";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				System.out.println("---------------------");
				System.out.println("ID: " + rs.getInt("Id"));
				System.out.println("Name: " + rs.getString("name"));
				System.out.println("eMail: " + rs.getString("email"));
				System.out.println("Age: " + rs.getInt("age"));
				System.out.println("course: " + rs.getString("course"));
				System.out.println("MObile number: " + rs.getString("mobile"));
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
