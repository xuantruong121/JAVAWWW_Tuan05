package iuh.fit.lab05_jspadvance.model;

public class DienThoai {
    private int madt;
    private String tendt;
    private String namsanxuat;
    private String cauhinh;
    private NhaCungCap ncc;
    private String hinhanh;

    public DienThoai() {
    }

    public DienThoai(int madt, String tendt, String namsanxuat, String cauhinh, NhaCungCap ncc, String hinhanh) {
        this.madt = madt;
        this.tendt = tendt;
        this.namsanxuat = namsanxuat;
        this.cauhinh = cauhinh;
        this.ncc = ncc;
        this.hinhanh = hinhanh;
    }

    public DienThoai(String tendt, String namsanxuat, String cauhinh, NhaCungCap ncc, String hinhanh) {
        this.tendt = tendt;
        this.namsanxuat = namsanxuat;
        this.cauhinh = cauhinh;
        this.ncc = ncc;
        this.hinhanh = hinhanh;
    }

    public int getMadt() {
        return madt;
    }

    public void setMadt(int madt) {
        this.madt = madt;
    }

    public String getTendt() {
        return tendt;
    }

    public void setTendt(String tendt) {
        this.tendt = tendt;
    }

    public String getNamsanxuat() {
        return namsanxuat;
    }

    public void setNamsanxuat(String namsanxuat) {
        this.namsanxuat = namsanxuat;
    }

    public String getCauhinh() {
        return cauhinh;
    }

    public void setCauhinh(String cauhinh) {
        this.cauhinh = cauhinh;
    }

    public NhaCungCap getNcc() {
        return ncc;
    }

    public void setNcc(NhaCungCap ncc) {
        this.ncc = ncc;
    }

    public String getHinhanh() {
        return hinhanh;
    }

    public void setHinhanh(String hinhanh) {
        this.hinhanh = hinhanh;
    }
}
