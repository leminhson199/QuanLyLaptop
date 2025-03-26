/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.DonHang;
import Model.NhanVien;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DonHangDAO {
    public boolean insert(DonHang dh){
        String sql="insert into DONHANG(MaDH, MaNV, MaKH, TongTien, NgayTao) values(?,?,?,?,?)";
        try {
            Connection conn= DataConnection.open();
            PreparedStatement ps= conn.prepareCall(sql);
            ps.setString(1, dh.getMaDH());
            ps.setString(2, dh.getMaNV());
            ps.setString(3, dh.getMaKH());
            ps.setFloat(4, dh.getTongTien());
            ps.setDate(5, (java.sql.Date) dh.getNgayTao());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(DonHang dh){
        String sql="update DONHANG set MaNV=?, MaKH=?, TongTien=?, NgayTao=? where MaDH=?";
        try {
            Connection conn= DataConnection.open();
            PreparedStatement ps= conn.prepareCall(sql);
            ps.setString(1, dh.getMaNV());
            ps.setString(2, dh.getMaKH());
            ps.setFloat(3, dh.getTongTien());
            ps.setDate(4, (java.sql.Date) dh.getNgayTao());
            ps.setString(5, dh.getMaDH());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(DonHang dh){
        String sql="delete from DONHANG where MaDH=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareCall(sql);
            ps.setString(1, dh.getMaDH());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<DonHang> FindAll(){
        String sql= "select * from DONHANG";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareCall(sql);
            List<DonHang> list =new ArrayList<>();
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                DonHang dh=new DonHang();
                dh.setMaDH(rs.getString("MaDH"));
                dh.setMaNV(rs.getString("MaNV"));
                dh.setMaKH(rs.getString("MaKH"));
                dh.setTongTien(rs.getFloat("TongTien"));
                dh.setNgayTao(rs.getDate("NgayTao"));
                list.add(dh);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public DonHang FindId(String maDH){
        String sql="Select * from DONHANG where MaDH=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareCall(sql);
            ps.setString(1, maDH);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                DonHang dh=new DonHang();
                dh.setMaDH(rs.getString("MaDH"));
                dh.setMaNV(rs.getString("MaNV"));
                dh.setMaKH(rs.getString("MaKH"));
                dh.setTongTien(rs.getFloat("TongTien"));
                dh.setNgayTao(rs.getDate("NgayTao"));
                return dh;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<String> getMaNV(){
        String sql="Select MaNV From NHANVIEN";
        List<String> dsMaNV = new ArrayList<>();
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p= conn.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                dsMaNV.add(rs.getString("MaNV"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsMaNV;
        
    }
    
    public List<String> getMaKH(){
        String sql="Select MaKH From KHACHHANG";
        List<String> dsMaKH = new ArrayList<>();
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p= conn.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                dsMaKH.add(rs.getString("MaKH"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsMaKH;
        
    }
}
