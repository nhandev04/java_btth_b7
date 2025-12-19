package entity;

public class NhanVien {
    private String maNv;
    private String hoTen;
    private String chucVu;

    public NhanVien() {
    }

    public NhanVien(String maNv, String hoTen, String chucVu) {
        this.maNv = maNv;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
    }

    public String getMaNv() {
        return maNv;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    @Override
    public String toString() {
        return "NhanVien{" +
                "maNv='" + maNv + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", chucVu='" + chucVu + '\'' +
                '}';
    }
}
