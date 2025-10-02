package iuh.fit.lab05_jspadvance.model;

public class NhaCungCap {
    private int mancc;
    private String tennhacc;
    private String diachi;
    private String sodienthoai;

    public NhaCungCap(int mancc, String tennhacc, String diachi, String sodienthoai) {
        this.mancc = mancc;
        this.tennhacc = tennhacc;
        this.diachi = diachi;
        this.sodienthoai = sodienthoai;
    }

    public NhaCungCap() {
    }

    public int getMancc() {
        return mancc;
    }

    public void setMancc(int mancc) {
        this.mancc = mancc;
    }

    public String getTennhacc() {
        return tennhacc;
    }

    public void setTennhacc(String tennhacc) {
        this.tennhacc = tennhacc;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public String getSodienthoai() {
        return sodienthoai;
    }

    public void setSodienthoai(String sodienthoai) {
        this.sodienthoai = sodienthoai;
    }
}
