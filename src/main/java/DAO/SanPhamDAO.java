/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.NhaCungCap;
import Model.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class SanPhamDAO {
   
    public boolean insert(SanPham sp){
        String sql="Insert into SANPHAM (MaSP,MaNCC,TenSP,Hang,Gia,SoLuongTonKho,MoTa)"
                + "values(?,?,?,?,?,?,?)";
         try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, sp.getMasp());
            p.setString(2, sp.getMancc());
            p.setString(3, sp.getTensp());
            p.setString(4, sp.getHang());
            p.setFloat(5, sp.getGia());
            p.setInt(6, sp.getSoluongtonkho());
            p.setString(7, sp.getMota());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(SanPham sp){
        String sql="Update SANPHAM set MaNCC=?,TenSP=?,Hang=?,Gia=?,SoLuongTonKho=?,MoTa=? where MaSP=?";
         try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            
            p.setString(1, sp.getMancc());
            p.setString(2, sp.getTensp());
            p.setString(3, sp.getHang());
            p.setFloat(4, sp.getGia());
            p.setInt(5, sp.getSoluongtonkho());
            p.setString(6, sp.getMota());
            p.setString(7, sp.getMasp());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean delete(SanPham sp){
        String sql="DELETE FROM SANPHAM WHERE MaSP=?";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);           
           
            p.setString(1, sp.getMasp());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<SanPham> FindAll(){
        String sql="Select * from SANPHAM";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            List<SanPham> list = new ArrayList<>();
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                SanPham sp = new SanPham();
                sp.setMasp(rs.getString("MaSP"));
                sp.setMancc(rs.getString("MaNCC"));
                sp.setTensp(rs.getString("TenSP"));
                sp.setHang(rs.getString("Hang"));
                sp.setGia(rs.getFloat("Gia"));
                sp.setSoluongtonkho(rs.getInt("SoLuongTonKho"));
                sp.setMota(rs.getString("MoTa"));
                list.add(sp);
                
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
//    public List<NhaCungCap> FindMaNCC(){
//        String sql="Select MaNCC from NHACUNGCAP";
//        try {
//            Connection conn = DataConnection.open();
//            PreparedStatement p = conn.prepareStatement(sql);
//            List<SanPham> list = new ArrayList<>();
//            ResultSet rs = p.executeQuery();
//            while(rs.next()){
//                SanPham sp = new SanPham();
//                sp.setMasp(rs.getString("MaSP"));
//                sp.setMancc(rs.getString("MaNCC"));
//                sp.setTensp(rs.getString("TenSP"));
//                sp.setHang(rs.getString("Hang"));
//                sp.setGia(rs.getFloat("Gia"));
//                sp.setSoluongtonkho(rs.getInt("SoLuongTonKho"));
//                sp.setMota(rs.getString("MoTa"));
//                list.add(sp);
//                
//            }
//            return list;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
    
    public ArrayList<NhaCungCap> getcboMaNCC(){
        ArrayList<NhaCungCap> getMaNCC = new ArrayList<>();
        String sql="Select MaNCC,TenNCC from NHACUNGCAP";
        try {
            Connection con = DataConnection.open();
            PreparedStatement p = con.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                    NhaCungCap ncc = new NhaCungCap();
                
                ncc.setMaNCC(rs.getString("MaNCC"));
                ncc.setTenNCC(rs.getString("TenNCC"));
                getMaNCC.add(ncc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return getMaNCC;
    }
}
