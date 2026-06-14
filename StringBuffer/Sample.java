package StringBuffer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Sample {
	Scanner sc = new Scanner(System.in);
	int id, salary;
	String name, address;

	public void AddData() throws ClassNotFoundException, SQLException {
		System.out.println("Enter the id:-");
		id = sc.nextInt();
		System.out.println("Enter The Name:-");
		name = sc.next();
		System.out.println("Enter The Address:-");
		address = sc.next();
		System.out.println("Enter The Salary:-");
		salary = sc.nextInt();

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost/programmer", "root", "mysql123");
		PreparedStatement ps = con.prepareStatement("insert into employee1 values(?,?,?,?)");
		// String s="Select * from employee1";
		// ResultSet rs=ps.executeQuery(s);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, address);
		ps.setInt(4, salary);
		ps.executeUpdate();
	}
	public void added() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost/programmer", "root", "mysql123");
		PreparedStatement ps = con.prepareStatement("insert into employee1 values(?,?,?,?);");
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, address);
		ps.setInt(4, salary);
		ps.executeUpdate();
		System.out.println("inserted");
	}
	public void UpdateData() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost/programmer", "root", "mysql123");
		PreparedStatement ps = con.prepareStatement("update employee1 set name=?,address=?,salary=? where id=?;");
		ps.setString(1, "Ram");
		ps.setString(2, "Nanded");

		ps.setInt(3, 90000);
		ps.setInt(4, 105);
		ps.executeUpdate();
		System.out.println("Data Updated Sucessfully...");
	}
	public void DeleteData() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost/programmer", "root", "mysql123");
		PreparedStatement ps = con.prepareStatement("delete from employee1 where id=?;");

		ps.setInt(1, 85);
		ps.executeUpdate();
		System.out.println("Data Deleted Sucessfully...");
	}
	public void viewData() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost/programmer", "root", "mysql123");
		Statement s1 = con.createStatement();
		String q = "Select * from employee1";

		ResultSet rs = s1.executeQuery(q);

		while (rs.next()) {
			System.out.println();
			System.out.println("ID:-" + rs.getInt(1));
			System.out.println("Name:-" + rs.getString(2));
			System.out.println("Add:-" + rs.getNString(3));
			System.out.println("Salary-" + rs.getInt(4));
		}
		System.out.println("Data viewed Sucessfully...");
	}
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Sample obj = new Sample();
		Scanner sc = new Scanner(System.in);
		int i = 1;
		// while(i<=1)
		// {
		System.out.println("1.Add Employee" + "\n2.Update The Employee" + "\n3.Delete The Employee Data"
				+ "\n4.View Employee Data");
		System.out.println("Enter Choice");
		int ch = 0;

		ch = sc.nextInt();
		switch (ch) {
		case 1:
			obj.AddData();
			obj.viewData();
			break;

		case 2:
			obj.UpdateData();
			obj.viewData();
			break;

		case 3:
			obj.DeleteData();
			obj.viewData();
			break;

		case 4:
			obj.viewData();
			break;

		case 5:
			i++;
		}
	}
}