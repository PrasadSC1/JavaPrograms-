package operation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import crudDemo.jdbcConnection;

/**
 * Servlet implementation class Deletion
 */
@WebServlet("/deletion")
public class Deletion extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		jdbcConnection connection = new jdbcConnection();
		Connection con = null;
		try {
			con = connection.getConnection();

			PreparedStatement statement = con.prepareStatement("delete from student where id=?");
			
			statement.setInt(1, id);
			
			
			int executeUpdate = statement.executeUpdate();
			System.out.println(executeUpdate);

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
