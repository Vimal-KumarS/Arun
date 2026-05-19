package org.mySQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement; // ✅ correct import

public class SampleSQLClass {

	public static void main(String[] args) throws SQLException {

		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Kumar", "root", "root");

			Statement stmt = con.createStatement(); // no casting needed

			String s = "INSERT INTO EMPLOYEE (EmpFirstName, EmpLastName, EmpAge, EmpSalary) VALUES ('Suji', 'Kumar', 23, 15000)";
			stmt.execute(s);

			con.close();

			System.out.println("Query Executed");

		} catch (Exception e) {
			System.out.println("invalid");
		}
	}
}