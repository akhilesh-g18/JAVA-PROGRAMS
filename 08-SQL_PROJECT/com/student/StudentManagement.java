package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagement {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your name ");
		String name = s.nextLine();
		System.out.println("Enter your mail ID:");
		String email = s.nextLine();
		System.out.println("Enter your age");
		int age = s.nextInt();
		s.nextLine();
		System.out.println("Enter Course:");
		String course = s.nextLine();
		System.out.println("Enter your mobile number:");
		String mbl = s.nextLine();
		s.close();
		String sql = "insert into student" + "(name,email,age,course,mobile)" + "values (?,?,?,?,?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4, course);
			ps.setString(5, mbl);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println("Student Inserted Successfully ");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}
}
