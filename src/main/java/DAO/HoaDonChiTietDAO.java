/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.HoaDonChiTiet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaDonChiTietDAO {
    public boolean insert(HoaDonChiTiet hdct){
        String sql="insert into HOADONCHITIET values ?,?,?,?,?,?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, hdct.getMaHDCT());
            ps.setString(2, hdct.getMaHD());
            ps.setString(3, hdct.getMaDH());
            ps.setString(4, hdct.getMaSP());
            ps.setInt(5, hdct.getSoLuong());
            ps.setFloat(6, hdct.getThanhTien());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(HoaDonChiTiet hdct){
        String sql="update HOADONCHITIET set MaHD=?, MaDH=?, MaSP=?, SoLuong=?, ThanhTien=? where MaHoaDonChiTiet=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, hdct.getMaHD());
            ps.setString(2, hdct.getMaDH());
            ps.setString(3, hdct.getMaSP());
            ps.setInt(4, hdct.getSoLuong());
            ps.setFloat(5, hdct.getThanhTien());
            ps.setString(6, hdct.getMaHDCT());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(String maHDCT){
        String sql="delete from HOADONCHITIET where MaHoaDonChiTiet=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, maHDCT);
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<HoaDonChiTiet> findAll(){
        String sql="select * from HOADONCHITIET";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            List<HoaDonChiTiet> list=new ArrayList<>();
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                HoaDonChiTiet hdct=new HoaDonChiTiet();
                hdct.setMaHDCT(rs.getString("MaHoaDonChiTiet"));
                hdct.setMaHD(rs.getString("MaHD"));
                hdct.setMaDH(rs.getString("MaDH"));
                hdct.setMaSP(rs.getString("MaSP"));
                hdct.setSoLuong(rs.getInt("SoLuong"));
                hdct.setThanhTien(rs.getFloat("ThanhTien"));
                list.add(hdct);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public HoaDonChiTiet findId(String maHDCT){
        String sql="Select * from HOADONCHITIET where MaHoaDonChiTiet=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, maHDCT);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                HoaDonChiTiet hdct=new HoaDonChiTiet();
                hdct.setMaHDCT(rs.getString("MaHoaDonChiTiet"));
                hdct.setMaHD(rs.getString("MaHD"));
                hdct.setMaDH(rs.getString("MaDH"));
                hdct.setMaSP(rs.getString("MaSP"));
                hdct.setSoLuong(rs.getInt("SoLuong"));
                hdct.setThanhTien(rs.getFloat("ThanhTien"));
                return hdct;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
}
