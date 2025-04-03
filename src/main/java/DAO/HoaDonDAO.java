/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.HoaDon;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaDonDAO {
    public boolean insert(HoaDon hd){
        String sql= "insert into HOADON(MaHD, MaKH, MaSP, NgayTaoHoaDon, TongTien) values (?,?,?,?,?)";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, hd.getMaHD());
            ps.setString(2, hd.getMaKH());
            ps.setString(3, hd.getMaSP());
            ps.setDate(4, (Date) hd.getNgayTao());
            ps.setFloat(5, hd.getTongTien());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(HoaDon hd){
        String sql="update HOADON set MaKH=?, MaSP=?, NgayTaoHoaDon=?, TongTien=? where MaHD=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, hd.getMaKH());
            ps.setString(2, hd.getMaSP());
            ps.setDate(3, (Date) hd.getNgayTao());
            ps.setFloat(4, hd.getTongTien());
            ps.setString(5, hd.getMaHD());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(HoaDon hd){
        String sql="delete from HOADON where MaHD=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, hd.getMaHD());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<HoaDon> findAll(){
        String sql="select * from HOADON";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            List<HoaDon> list=new ArrayList<>();
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                HoaDon hd=new HoaDon();
                hd.setMaHD(rs.getString("MaHD"));
                hd.setMaKH(rs.getString("MaKH"));
                hd.setMaSP(rs.getString("MaSP"));
                hd.setNgayTao(rs.getDate("NgayTaoHoaDon"));
                hd.setTongTien(rs.getFloat("TongTien"));
                list.add(hd);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public HoaDon findId(String maHD){
        String sql="Select * from HOADON where MaHD=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, maHD);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                HoaDon hd=new HoaDon();
                hd.setMaHD(rs.getString("MaHD"));
                hd.setMaKH(rs.getString("MaKH"));
                hd.setMaSP(rs.getString("MaSP"));
                hd.setNgayTao(rs.getDate("NgayTaoHoaDon"));
                hd.setTongTien(rs.getFloat("TongTien"));
                return hd;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public String getMaKH(String MaDHCT){
        HoaDon hd=new HoaDon();
        String sql="select MaKH from DONHANGCHITIET where MaDonHangChiTiet=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, MaDHCT);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                hd.setMaKH(rs.getString("MaKH"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
