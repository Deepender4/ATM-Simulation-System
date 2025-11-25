package com.atm.dao;
import com.atm.model.Transaction;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
public class TransactionDAO {
    public boolean create(Transaction t) throws SQLException {
        String sql = "INSERT INTO transactions(account_id, type, amount, timestamp) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, t.getAccountId()); ps.setString(2, t.getType()); ps.setDouble(3, t.getAmount()); ps.setString(4, t.getTimestamp().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            return ps.executeUpdate() == 1;
        }
    }
    public List<Transaction> findByAccount(int accountId) throws SQLException {
        String sql = "SELECT id, account_id, type, amount, timestamp FROM transactions WHERE account_id = ?";
        List<Transaction> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt("id"), rs.getInt("account_id"), rs.getString("type"), rs.getDouble("amount"), LocalDateTime.parse(rs.getString("timestamp"))));
                }
            }
        }
        return list;
    }
}
