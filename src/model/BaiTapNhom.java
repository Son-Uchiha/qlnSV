package model;

public class BaiTapNhom {
    private int maBT;
    private String tenBT;
    private String kieuBT; // 'BT nhỏ' | 'BT lớn' | 'BT chuyên đề'
    private int tongThoiGian;

    public BaiTapNhom() {
    }

    public BaiTapNhom(int maBT, String tenBT, String kieuBT, int tongThoiGian) {
        this.maBT = maBT;
        this.tenBT = tenBT;
        this.kieuBT = kieuBT;
        this.tongThoiGian = tongThoiGian;
    }

    public int getMaBT() {
        return maBT;
    }

    public void setMaBT(int maBT) {
        this.maBT = maBT;
    }

    public String getTenBT() {
        return tenBT;
    }

    public void setTenBT(String tenBT) {
        this.tenBT = tenBT;
    }

    public String getKieuBT() {
        return kieuBT;
    }

    public void setKieuBT(String kieuBT) {
        this.kieuBT = kieuBT;
    }

    public int getTongThoiGian() {
        return tongThoiGian;
    }

    public void setTongThoiGian(int tongThoiGian) {
        this.tongThoiGian = tongThoiGian;
    }

    @Override
    public String toString() {
        return tenBT + " (" + maBT + ")";
    }
}