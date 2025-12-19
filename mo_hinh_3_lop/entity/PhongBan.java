package entity;

public class PhongBan {
    private String maPb;
    private String tenPb;

    public PhongBan() {
    }

    public PhongBan(String maPb, String tenPb) {
        this.maPb = maPb;
        this.tenPb = tenPb;
    }

    public String getMaPb() {
        return maPb;
    }

    public void setMaPb(String maPb) {
        this.maPb = maPb;
    }

    public String getTenPb() {
        return tenPb;
    }

    public void setTenPb(String tenPb) {
        this.tenPb = tenPb;
    }

    @Override
    public String toString() {
        return "PhongBan{" +
                "maPb='" + maPb + '\'' +
                ", tenPb='" + tenPb + '\'' +
                '}';
    }
}
