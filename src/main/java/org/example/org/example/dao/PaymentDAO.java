package org.example.dao;

import org.example.database.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class PaymentDAO {
    public List<Object[]> getAll() throws SQLException {
        List<Object[]> rows=new ArrayList<>();
        String sql="SELECT payment_id, booking_id, guest_name, room_number, amount, payment_method, payment_date "
                + "FROM v_payment_details ORDER BY payment_id";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){
            while(r.next()) rows.add(new Object[]{
                    r.getInt("payment_id"), r.getObject("booking_id"),
                    r.getString("guest_name"), r.getObject("room_number"),
                    r.getBigDecimal("amount"), r.getString("payment_method"),
                    r.getDate("payment_date")
            });
        }
        return rows;
    }
    public void add(Integer bookingId,double amount,String method,java.sql.Date date)throws SQLException{
        String sql="INSERT INTO payments(booking_id,amount,payment_method,payment_date) VALUES(?,?,?,?)";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            if(bookingId==null)p.setNull(1,Types.INTEGER);else p.setInt(1,bookingId);
            p.setDouble(2,amount);p.setString(3,method);p.setDate(4,date);p.executeUpdate();
        }
    }
    public void update(int id,Integer bookingId,double amount,String method,java.sql.Date date)throws SQLException{
        String sql="UPDATE payments SET booking_id=?,amount=?,payment_method=?,payment_date=? WHERE payment_id=?";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            if(bookingId==null)p.setNull(1,Types.INTEGER);else p.setInt(1,bookingId);
            p.setDouble(2,amount);p.setString(3,method);p.setDate(4,date);p.setInt(5,id);p.executeUpdate();
        }
    }
    public void delete(int id)throws SQLException{
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM payments WHERE payment_id=?")){
            p.setInt(1,id);p.executeUpdate();
        }
    }
}
