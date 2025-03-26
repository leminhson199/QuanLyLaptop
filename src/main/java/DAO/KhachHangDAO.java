/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.KhachHang;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class KhachHangDAO {
    public boolean insert(KhachHang kh){
        String sql="Insert into KHACHHANG (MaKH,TenKH,Email,SoDienThoai,DiaChi)"
                + "values(?,?,?,?,?)";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, kh.getMaKH());
            p.setString(2, kh.getTenKH());
            p.setString(3, kh.getGmail());
            p.setString(4, kh.getSDT());
            p.setString(5, kh.getDiaChi());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(KhachHang kh){
        String sql="Update KHACHHANG set TenKH=?,Email=?,SoDienThoai=?,DiaChi=? where MaKH=? ";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(5, kh.getMaKH());
            p.setString(1, kh.getTenKH());
            p.setString(2, kh.getGmail());
            p.setString(3, kh.getSDT());
            p.setString(4, kh.getDiaChi());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(KhachHang kh){
        String sql="Delete KHACHHANG where MaKH=? ";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, kh.getMaKH());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<KhachHang> FindAll(){
        String sql="Select * from KHACHHANG";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            List<KhachHang> list = new ArrayList<>();
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("MaKH"));
                kh.setTenKH(rs.getString("TenKH"));
                kh.setGmail(rs.getString("Email"));
                kh.setSDT(rs.getString("SoDienThoai"));
                kh.setDiaChi(rs.getString("DiaChi"));
                list.add(kh);
                
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public KhachHang FindId(String maKH){
        String sql="Select * from KHACHHANG where MaKH=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, maKH);
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("MaKH"));
                kh.setTenKH(rs.getString("TenKH"));
                kh.setGmail(rs.getString("Email"));
                kh.setSDT(rs.getString("SoDienThoai"));
                kh.setDiaChi(rs.getString("DiaChi"));
                return kh;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
