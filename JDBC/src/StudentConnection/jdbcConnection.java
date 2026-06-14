package StudentConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class jdbcConnection {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager
				.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "Prasad@123");
			String query = "select * from users";

//			PreparedStatement statement = con.prepareStatement(query);
//			statement.setString(1,"abc");	
//			statement.execute();

//			Statement statement = con.createStatement();
//			ResultSet resultSet = statement.executeQuery(query);
//			while (resultSet.next()) {
//				int id = resultSet.getInt(1);
//				String name = resultSet.getString(2);
//				String email = resultSet.getString(3);
//				String password = resultSet.getString(4);
//				
//				System.out.println(id+" "+name+" "+email+" "+password);
//			}

			
			
			
			System.out.println("added");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}