package com.atm.dao;
import com.atm.model.Account;
import com.atm.model.SavingsAccount;
import com.atm.model.CurrentAccount;
import java.sql.*;
public class AccountDAO implements DAO<Account> {
    @Override public Account findById(int id) throws SQLException {
        String sql = "SELECT account_id, type, balance, meta FROM accounts WHERE account_id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String type = rs.getString("type");
                    double balance = rs.getDouble("balance");
                    double meta = rs.getDouble("meta");
                    if ("SAVINGS".equals(type)) return new SavingsAccount(id, balance, meta);
                    else return new CurrentAccount(id, balance, meta);
                }
            }
        }
        return null;
    }
    @Override public boolean create(Account a) throws SQLException {
        String sql = "INSERT INTO accounts(account_id, type, balance, meta) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, a.getAccountId());
            String type = (a instanceof SavingsAccount) ? "SAVINGS" : "CURRENT";
            ps.setString(2, type);
            ps.setDouble(3, a.getBalance());
            double meta = 0.0;
            if (a instanceof SavingsAccount) meta = ((SavingsAccount)a).calculateInterest();
            if (a instanceof CurrentAccount) meta = ((CurrentAccount)a).overdraftLimit;
            ps.setDouble(4, meta);
            return ps.executeUpdate() == 1;
        }
    }
    @Override public boolean update(Account a) throws SQLException {
        String sql = "UPDATE accounts SET balance=?, meta=? WHERE account_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, a.getBalance());
            double meta = 0.0;
            if (a instanceof SavingsAccount) meta = ((SavingsAccount)a).calculateInterest();
            if (a instanceof CurrentAccount) meta = ((CurrentAccount)a).overdraftLimit;
            ps.setDouble(2, meta);
            ps.setInt(3, a.getAccountId());
            return ps.executeUpdate() == 1;
        }
    }
}
