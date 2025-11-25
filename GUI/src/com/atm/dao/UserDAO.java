package com.atm.dao;
import com.atm.model.User;
import java.sql.*;
public class UserDAO implements DAO<User> {
    @Override public User findById(int id) throws SQLException {
        String sql = "SELECT id, name, pin, account_id FROM users WHERE id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new User(rs.getInt("id"), rs.getString("name"), rs.getString("pin"), rs.getInt("account_id"));
            }
        }
        return null;
    }
    @Override public boolean create(User u) throws SQLException {
        String sql = "INSERT INTO users(id,name,pin,account_id) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, u.getId()); ps.setString(2, u.getName()); ps.setString(3, u.getPin()); ps.setInt(4, u.getAccountId());
            return ps.executeUpdate() == 1;
        }
    }
    @Override public boolean update(User u) throws SQLException {
        String sql = "UPDATE users SET name=?, pin=?, account_id=? WHERE id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getName()); ps.setString(2, u.getPin()); ps.setInt(3, u.getAccountId()); ps.setInt(4, u.getId());
            return ps.executeUpdate() == 1;
        }
    }
}
