/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.DonHang;
import Model.DonHangChiTiet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class DonHangChiTietDAO {

    public boolean insert(DonHangChiTiet dhct) {
        String sql = "INSERT INTO DONHANGCHITIET values"
                + "(?,?,?,?,?)";
        try {
            Connection con = DataConnection.open();
            PreparedStatement preStm = con.prepareStatement(sql);
            preStm.setString(1, dhct.getMaDonHangChiTiet());
            preStm.setString(2, dhct.getMaDH());
            preStm.setString(3, dhct.getMaSP());
            preStm.setInt(4, dhct.getSoLuong());
            preStm.setFloat(5, dhct.getThanhTien());
            return preStm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<String> getMaSP() {
        String sql = "Select MaSP From SANPHAM";
        List<String> dsMaSP = new ArrayList<>();
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            while (rs.next()) {
                dsMaSP.add(rs.getString("MaSP"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsMaSP;

    }

    public List<DonHangChiTiet> FindAll() {
        String sql = "select * from DONHANGCHITIET";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement ps = conn.prepareCall(sql);
            List<DonHangChiTiet> list = new ArrayList<>();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DonHangChiTiet dh = new DonHangChiTiet(sql, sql, sql, 0, 0);
                dh.setMaDonHangChiTiet(rs.getString("MaDonHangChiTiet"));
                dh.setMaDH(rs.getString("MaDH"));
                dh.setMaSP(rs.getString("MaSP"));
                dh.setSoLuong(rs.getInt("SoLuong"));
                dh.setThanhTien(rs.getFloat("ThanhTien"));
                list.add(dh);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public float getDonGiaBySP(String MaSP) {
        float Gia = 0;
        String sql = "SELECT Gia from SANPHAM where MaSP=?";
        try {
            Connection con = DataConnection.open();
            PreparedStatement preStm = con.prepareStatement(sql);
            preStm.setString(1, MaSP);
            ResultSet rs = preStm.executeQuery();
            if (rs.next()) {
                Gia = rs.getFloat("Gia");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Gia;
    }

    public boolean update(DonHangChiTiet dhct) {
        String sql = "UPDATE DONHANGCHITIET set MaDH=?,MaSP=?,SoLuong=?,ThanhTien=? where MaDonHangChiTiet=?";
        try {
            Connection con = DataConnection.open();
            PreparedStatement preStm = con.prepareStatement(sql);
            preStm.setString(1, dhct.getMaDH());
            preStm.setString(2, dhct.getMaSP());
            preStm.setInt(3, dhct.getSoLuong());
            preStm.setFloat(4, dhct.getThanhTien());
            preStm.setString(5, dhct.getMaDonHangChiTiet());
            return preStm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public DonHangChiTiet FindId(String maDHCT) {
        String sql = "Select * from DONHANGCHITIET where MaDonHangChiTiet=?";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement ps = conn.prepareCall(sql);
            ps.setString(1, maDHCT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                DonHangChiTiet dh = new DonHangChiTiet(sql, sql, sql, 0, 0);
                dh.setMaDonHangChiTiet(rs.getString("MaDonHangChiTiet"));
                dh.setMaDH(rs.getString("MaDH"));
                dh.setMaSP(rs.getString("MaSP"));
                dh.setSoLuong(rs.getInt("SoLuong"));
                dh.setThanhTien(rs.getFloat("ThanhTien"));
                return dh;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<String> getMaDH() {
        String sql = "Select MaDH From  DONHANG";
        List<String> dsMaDH = new ArrayList<>();
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            while (rs.next()) {
                dsMaDH.add(rs.getString("MaDH"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsMaDH;

    }

    public boolean delete(DonHangChiTiet dh) {
        String sql = "DELETE FROM DONHANGCHITIET WHERE MaDonHangChiTiet=?";
        try {
            Connection con = DataConnection.open();
            PreparedStatement preStm = con.prepareStatement(sql);
            preStm.setString(1, dh.getMaDH());
            return preStm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
