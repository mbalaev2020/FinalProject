package FINAL; //makhmud Balaev
import java.sql.*;
import java.util.ArrayList;
import java.util.Map;
public class DBUtil {
	private static Connection connection;
	private ResultSet resultSet;
	
	
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Connecting...");
			String URL = "jdbc:mysql://database-cuny.c4piq2ndsfvh.us-west-1.rds.amazonaws.com:3306/CUNY_DB?useSSL=false";
			connection = DriverManager.getConnection(URL, "cst4713", "password1");
			
		}
		catch(ClassNotFoundException | SQLException ex){
			ex.printStackTrace();
		}
	}


	public ResultSet getQuery(String sqlstr) throws SQLException, ClassNotFoundException{
		try{
			Statement statement = connection.createStatement();
			resultSet = statement.executeQuery(sqlstr);
	}
		catch (SQLException ex) {
			ex.getMessage();
			ex.printStackTrace();
		}
		return resultSet;
	}

	public void updateValues(String query) throws SQLException, ClassNotFoundException{
		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(query);
		}
		catch(SQLException ex) {
			ex.getMessage();
			ex.printStackTrace();
		}

	}


	public void closeConn() throws SQLException{
		connection.close();
		
	}
}
