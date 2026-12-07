package org.example.dao;

import org.example.database.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public List<Object[]> getAll() throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT employee_id, full_name, position, phone, salary FROM employees ORDER BY employee_id";
        try (Connection c=DatabaseConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql);
             ResultSet r=p.executeQuery()) {
            while(r.next()) rows.add(new Object[]{r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getBigDecimal(5)});
        }
        return rows;
    }
    public void add(String name,String position,String phone,double salary)throws SQLException{
        String sql="INSERT INTO employees(full_name,position,phone,salary) VALUES(?,?,?,?)";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,name);p.setString(2,position);p.setString(3,phone);p.setDouble(4,salary);p.executeUpdate();
        }
    }
    public void update(int id,String name,String position,String phone,double salary)throws SQLException{
        String sql="UPDATE employees SET full_name=?,position=?,phone=?,salary=? WHERE employee_id=?";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,name);p.setString(2,position);p.setString(3,phone);p.setDouble(4,salary);p.setInt(5,id);p.executeUpdate();
        }
    }
    public void delete(int id)throws SQLException{
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM employees WHERE employee_id=?")){
            p.setInt(1,id);p.executeUpdate();
        }
    }
}
