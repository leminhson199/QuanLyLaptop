/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import GiaoDien.DonHangJFrame;

/**
 *
 * @author famut
 */
public class DonHangChiTiet {
    private String MaDonHangChiTiet,MaDH,MaSP;
    private int SoLuong;
    private float ThanhTien;

    @Override
    public String toString() {
        return "DonHangChiTiet{" + '}';
    }

    public String getMaDonHangChiTiet() {
        return MaDonHangChiTiet;
    }

    public void setMaDonHangChiTiet(String MaDonHangChiTiet) {
        this.MaDonHangChiTiet = MaDonHangChiTiet;
    }

    public String getMaDH() {
        return MaDH;
    }

    public void setMaDH(String MaDH) {
        this.MaDH = MaDH;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int SoLuong) {
        this.SoLuong = SoLuong;
    }

    public float getThanhTien() {
        return ThanhTien;
    }

    public void setThanhTien(float ThanhTien) {
        this.ThanhTien = ThanhTien;
    }

    public DonHangChiTiet(DonHangJFrame aThis, boolean par) {
    }

    public DonHangChiTiet(String MaDonHangChiTiet, String MaDH, String MaSP, int SoLuong, float ThanhTien) {
        this.MaDonHangChiTiet = MaDonHangChiTiet;
        this.MaDH = MaDH;
        this.MaSP = MaSP;
        this.SoLuong = SoLuong;
        this.ThanhTien = ThanhTien;
    }
    
}
