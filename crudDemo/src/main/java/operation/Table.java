package operation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import crudDemo.jdbcConnection;

@WebServlet("/table")
public class Table extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		jdbcConnection jdbcConnection = new jdbcConnection();
		Connection connection = null;
		try {
			connection = jdbcConnection.getConnection();
			Statement statement = connection.createStatement();

			ResultSet resultSet = statement.executeQuery("select * from student");

			PrintWriter out = response.getWriter();

			out.println(" <html> <head><title> student Data </title> </head>  <boby> ");

			out.println("<table border ='1'>");
			out.println("<tr> <th> id </th> <td> name </th><th> dept </th> ");

			while (resultSet.next()) {
				int id = resultSet.getInt(1);

				String name = resultSet.getString(2);

				String dept = resultSet.getString(3);

				out.println("<tr>");
				out.println("<td>" + id + "</td>");
				out.println("<td>" + name + "</td>");
				out.println("<td>" + dept + "</td>");
				System.out.println(id + " " + name + " " + dept);

			}

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
