/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class DonHangChiTietDAO {
    //Tải dữ liệu từ bảng Đơn hàng chi tiết vào JTable
    public void loadTableData(String maDonHang){
        String sql= "Select * from DONHANGCHITIET where MaDH=?";
        try {
            Connection conn=DataConnection.open();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, maDonHang);
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                
            }
        } catch (Exception e) {
        }
    }
    
    
}
