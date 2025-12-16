package com.spa.dao;

import com.spa.dto.BranchDTO;
import com.spa.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class BranchDAO {

    public List<BranchDTO> getAll() throws Exception {
        List<BranchDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tblBranches";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new BranchDTO(
                    rs.getInt("branchID"),
                    rs.getString("branchName"),
                    rs.getString("address"),
                    rs.getString("phone"),
                    rs.getBoolean("status")
                ));
            }
        }
        return list;
    }

    public boolean create(BranchDTO b) throws Exception {
        String sql = "INSERT INTO tblBranches(branchName, address, phone, status)"
                   + " VALUES (?, ?, ?, 1)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getBranchName());
            ps.setString(2, b.getAddress());
            ps.setString(3, b.getPhone());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(BranchDTO b) throws Exception {
        String sql = "UPDATE tblBranches SET branchName=?, address=?, phone=? WHERE branchID=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getBranchName());
            ps.setString(2, b.getAddress());
            ps.setString(3, b.getPhone());
            ps.setInt(4, b.getBranchID());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deactivate(int id) throws Exception {
        String sql = "UPDATE tblBranches SET status=0 WHERE branchID=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
