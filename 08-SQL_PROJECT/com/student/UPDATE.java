package com.student;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class UPDATE {
	public static void main(String[] args) {
		String sql = "update student SET mobile = ? WHERE Id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, "7032674578");
			ps.setInt(2, 4);

			int res = ps.executeUpdate();
			if (res > 0) {
				System.out.println("Student updated succesfully");
			} else {
				System.out.println("Update failed: Student not found");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
