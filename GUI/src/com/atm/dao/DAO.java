package com.atm.dao;
import java.sql.SQLException;
public interface DAO<T> {
    T findById(int id) throws SQLException;
    boolean create(T obj) throws SQLException;
    boolean update(T obj) throws SQLException;
}
