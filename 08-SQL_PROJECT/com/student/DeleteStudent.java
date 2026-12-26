package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent {

	public static void main(String[] args) {
		String sql = "delete from student where id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, 3);
			int res = ps.executeUpdate();
			if (res > 0) {
				System.out.println("Student deleted successfully");
			} else {
				System.out.println("Student not found");
			}
		} catch (Exception e) {
//			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

}
