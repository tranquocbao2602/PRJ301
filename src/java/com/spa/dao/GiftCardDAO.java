package com.spa.dao;

import com.spa.dto.GiftCardDTO;
import com.spa.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class GiftCardDAO {

    public List<GiftCardDTO> getAll() throws Exception {
        List<GiftCardDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tblGiftCards";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new GiftCardDTO(
                    rs.getInt("giftCardID"),
                    rs.getString("code"),
                    rs.getDouble("initialBalance"),
                    rs.getDouble("currentBalance"),
                    rs.getDate("expiryDate"),
                    rs.getBoolean("status")
                ));
            }
        }
        return list;
    }

    public boolean create(GiftCardDTO g) throws Exception {
        String sql = "INSERT INTO tblGiftCards(code, initialBalance, currentBalance, expiryDate, status)"
                   + " VALUES (?, ?, ?, ?, 1)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, g.getCode());
            ps.setDouble(2, g.getInitialBalance());
            ps.setDouble(3, g.getInitialBalance());
            ps.setDate(4, g.getExpiryDate());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean topUp(int id, double amount) throws Exception {
        String sql = "UPDATE tblGiftCards SET currentBalance = currentBalance + ? WHERE giftCardID=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deactivate(int id) throws Exception {
        String sql = "UPDATE tblGiftCards SET status=0 WHERE giftCardID=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
