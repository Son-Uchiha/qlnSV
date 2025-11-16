package model;

import java.time.LocalDate;

public class PhanCong {
    private int id;
    private int maSV;
    private int maBT;
    private LocalDate ngayThamGia;
    private String viTriCongViec;

    public PhanCong() {
    }

    public PhanCong(int id, int maSV, int maBT, LocalDate ngay, String vt) {
        this.id = id;
        this.maSV = maSV;
        this.maBT = maBT;
        this.ngayThamGia = ngay;
        this.viTriCongViec = vt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaSV() {
        return maSV;
    }

    public void setMaSV(int v) {
        this.maSV = v;
    }

    public int getMaBT() {
        return maBT;
    }

    public void setMaBT(int v) {
        this.maBT = v;
    }

    public LocalDate getNgayThamGia() {
        return ngayThamGia;
    }

    public void setNgayThamGia(LocalDate d) {
        this.ngayThamGia = d;
    }

    public String getViTriCongViec() {
        return viTriCongViec;
    }

    public void setViTriCongViec(String s) {
        this.viTriCongViec = s;
    }
}