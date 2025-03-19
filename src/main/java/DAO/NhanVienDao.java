/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Model.NhanVien;
import java.sql.*;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
/**
 *
 * @author Home
 */
public class NhanVienDao {
     public NhanVien findByID(String maNV){ 
           String sql   = "Select * from NHANVIEN where MaNV = ?";
try{
 Connection con = DataConnection.open();
 PreparedStatement preStm =con.prepareStatement(sql);
 preStm.setString(1,maNV);
 ResultSet rs = preStm.executeQuery();
 if(rs.next()){
 NhanVien nv = new NhanVien();
        nv.setMaNV(rs.getString("MaNV"));
        nv.setTenNV(rs.getString("TenNV"));
        nv.setMatKhau(rs.getString("MatKhau"));
        nv.setEmail(rs.getString("Email"));
        nv.setSoDienThoai(rs.getString("SoDienThoai"));
        nv.setGioiTinh(rs.getString("GioiTinh"));
        nv.setChucVu(Boolean.TRUE);
      //String MaNV, String TenNV, String MatKhau, String Email, String SoDienThoai, String GioiTinh, Boolean ChucVu
      //MaNV,TenNV,MatKhau,Email,SoDienThoai,GioiTinh,ChucVu
 return nv;
 }
}
catch(Exception ex){
ex.printStackTrace();
}
return null;
            }
   public boolean insertNhanVien(NhanVien nv){
    String sql ="insert into NHANVIEN(MaNV,TenNV,MatKhau,Email,SoDienThoai,GioiTinh,ChucVu)"
    + "Values(?,?,?,?,?,?,?)";
    try{
    Connection con = DataConnection.open();
    PreparedStatement preStm =con.prepareStatement(sql);
    preStm.setString(1,nv.getMaNV());
    preStm.setString(2,nv.getTenNV());
    preStm.setString(3,nv.getMatKhau());
    preStm.setString(4,nv.getEmail());
    preStm.setString(5,nv.getSoDienThoai());
    preStm.setString(6,nv.getGioiTinh());
    preStm.setBoolean(7,nv.getChucVu());
   



    
    
    return preStm.executeUpdate() > 0;
    }
    catch(Exception ex){
    ex.printStackTrace();
    }
        return false;
    }
    
     
   public List<NhanVien> LoadALLNhanVien(){     

        String sql = "Select * From NHANVIEN" ;
        try{
        Connection con = DataConnection.open();
        PreparedStatement preStm = con.prepareStatement(sql);
        List<NhanVien> NVlist = new ArrayList<>();
        ResultSet rs =  preStm.executeQuery();
        while(rs.next()) {
        NhanVien nv = new NhanVien();
        nv.setMaNV(rs.getString("MaNV"));
        nv.setTenNV(rs.getString("TenNV"));
        nv.setMatKhau(rs.getString("MatKhau"));
        nv.setEmail(rs.getString("Email"));
        nv.setSoDienThoai(rs.getString("SoDienThoai"));
        nv.setGioiTinh(rs.getString("GioiTinh"));
        nv.setChucVu(rs.getBoolean("ChucVu"));
    //String MaNV, String TenNV, String MatKhau, String Email, String SoDienThoai, String GioiTinh, Boolean ChucVu

      
        NVlist.add(nv);
        }       
        return NVlist;
        }catch(Exception ex){
            ex.printStackTrace();
        }
    return null;
    }

    
   public boolean delete(NhanVien NV) {
        String sql = "DELETE FROM NHANVIEN WHERE MaNV = ?";
        try (Connection con = DataConnection.open();
             PreparedStatement preStm = con.prepareStatement(sql)) {
             
            preStm.setString(1, NV.getMaNV());
            
            int row = preStm.executeUpdate();
            System.out.println("Xóa thành công: " + row + " dòng.");
            
            return row > 0;
        } catch (Exception ex) {
            ex.printStackTrace(); 
        }
        return false; 
    }
   //String MaNV, String TenNV, String MatKhau, String Email, String SoDienThoai, String GioiTinh, Boolean ChucVu
   public boolean update(NhanVien nv) {
        String sql = "UPDATE NHANVIEN SET TenNV = ?, MatKhau = ?, Email = ?, SoDienThoai = ?, GioiTinh =?, ChucVu = ? WHERE MaNV = ?";
        
        try (Connection con = DataConnection.open();
             PreparedStatement preStm = con.prepareStatement(sql)) {
            
            preStm.setString(1, nv.getTenNV());
            preStm.setString(2, nv.getMatKhau());
            preStm.setString(3, nv.getEmail());
            preStm.setString(4, nv.getSoDienThoai());
            preStm.setString(5, nv.getGioiTinh());
            preStm.setBoolean(6, nv.getChucVu());
            preStm.setString(7, nv.getMaNV());
            
 
            
            return preStm.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
