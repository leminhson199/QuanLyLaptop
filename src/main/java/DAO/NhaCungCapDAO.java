/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.NhaCungCap;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class NhaCungCapDAO {
    public List<NhaCungCap> FindAll(){
        String sql="Select * from NHACUNGCAP";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            List<NhaCungCap> list = new ArrayList<>();
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                NhaCungCap ncc = new NhaCungCap();
                ncc.setMaNCC(rs.getString("MaNCC"));
                ncc.setTenNCC(rs.getString("TenNCC"));
                ncc.setSDT(rs.getString("SoDienThoai"));
                ncc.setEmail(rs.getString("Email"));
                ncc.setDiaChi(rs.getString("DiaChi"));
                list.add(ncc);
                
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public NhaCungCap FindId(String maNCC){
        String sql="Select * from NHACUNGCAP where MaNCC=?";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, maNCC);
            ResultSet rs = p.executeQuery();
            while(rs.next()){
                NhaCungCap ncc = new NhaCungCap();
                ncc.setMaNCC(rs.getString("MaNCC"));
                ncc.setTenNCC(rs.getString("TenNCC"));
                ncc.setSDT(rs.getString("SoDienThoai"));
                ncc.setEmail(rs.getString("Email"));
                ncc.setDiaChi(rs.getString("DiaChi"));
                
                return ncc;
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean insert(NhaCungCap ncc){
        String sql="Insert into NHACUNGCAP (MaNCC,TenNCC,SoDienThoai,Email,DiaChi)"
                + "values(?,?,?,?,?)";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, ncc.getMaNCC());
            p.setString(2, ncc.getTenNCC());
            p.setString(3, ncc.getSDT());
            p.setString(4, ncc.getEmail());
            p.setString(5, ncc.getDiaChi());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(NhaCungCap ncc){
        String sql="Update NhaCungCap set TenNCC=?,SDT=?,Email=?,DiaChi=? where MaNCC=? ";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(5, ncc.getMaNCC());
            p.setString(1, ncc.getTenNCC());
            p.setString(2, ncc.getSDT());
            p.setString(3, ncc.getEmail());
            p.setString(4, ncc.getDiaChi());
            
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(NhaCungCap ncc){
        String sql="Delete NhaCungCap where MaNCC=?";
        try {
            Connection conn = DataConnection.open();
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, ncc.getMaNCC());   
            return p.executeUpdate()>0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
