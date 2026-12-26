package com.student;

import java.sql.Connection;

public class TestConnection {
	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if (con != null) {
			System.out.println("JDBC connected successfully");
		} else {
			System.out.println("JDBC connection failed");
		}
	}
}
