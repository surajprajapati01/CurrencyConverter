package com.currencyconverter.servlet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // Save a new transaction
    public static boolean save(int userId, String from, String to, double amount, double converted) {
        String sql = "INSERT INTO transactions (user_id, from_currency, to_currency, amount, converted_amount, created_at) VALUES (?, ?, ?, ?, ?, NOW())";

        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setString(2, from);
            pst.setString(3, to);
            pst.setDouble(4, amount);
            pst.setDouble(5, converted);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all transactions by user
    public static List<Transaction> getByUser(int userId) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE user_id = ? ORDER BY created_at DESC";

        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setUserId(rs.getInt("user_id"));
                t.setFromCurrency(rs.getString("from_currency"));
                t.setToCurrency(rs.getString("to_currency"));
                t.setAmount(rs.getDouble("amount"));
                t.setConvertedAmount(rs.getDouble("converted_amount"));
                t.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Database connection method
    private static Connection getConnection() throws SQLException {
        String jdbcURL = "jdbc:mysql://localhost:3306/currencydb";  // change DB name if different
        String dbUser = "root";                                    // your DB username
        String dbPassword = "Root@123";                            // your DB password

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
    }
}
