package com.currencyconverter.servlet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

	public static User login(String email, String password) {
	    User user = null;
	    String sql = "SELECT id, username, email FROM users WHERE email = ? AND password = ?";

	    try (Connection conn = getYourConnectionMethod();  // Your DB connection method
	         PreparedStatement pst = conn.prepareStatement(sql)) {

	        pst.setString(1, email);
	        pst.setString(2, password);

	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            user = new User();
	            user.setId(rs.getInt("id"));
	            user.setUsername(rs.getString("username"));
	            user.setEmail(rs.getString("email"));
	            // Password is not retrieved for security reasons
	        }

	        rs.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return user;
	}


	public static boolean register(User u) throws SQLException {
	    try (Connection conn = getYourConnectionMethod()) {
	        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
	        PreparedStatement pst = conn.prepareStatement(sql);
	        pst.setString(1, u.getUsername());
	        pst.setString(2, u.getPassword());
	        pst.setString(3, u.getEmail());
	        int rows = pst.executeUpdate();
	        System.out.println("Rows inserted: " + rows);
	        return rows > 0;
	    } catch(SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}


	private static Connection getYourConnectionMethod() throws SQLException {
	    String jdbcURL = "jdbc:mysql://localhost:3306/currencydb";  // adjust DB name and host
	    String dbUser = "root";                                     // your DB username
	    String dbPassword = "Root@123";                             // your DB password

	    Connection conn = null;
	    try {
	        // Load the MySQL JDBC driver (optional with newer JDBC versions)
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        // Establish the connection
	        conn = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	        throw new SQLException("MySQL JDBC Driver not found.");
	    }

	    return conn;
	}



}
