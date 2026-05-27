package library;

public class Book {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private int soLuongTrongKho;

    public Book(String maSach, String tenSach, String tacGia, int namXuatBan, int soLuongTrongKho) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.soLuongTrongKho = soLuongTrongKho;
    }

    // Getters
    public String getMaSach() { return maSach; }
    public String getTenSach() { return tenSach; }
    public String getTacGia() { return tacGia; }
    public int getNamXuatBan() { return namXuatBan; }
    public int getSoLuongTrongKho() { return soLuongTrongKho; }

    // Setters
    public void setMaSach(String maSach) { this.maSach = maSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }
    public void setNamXuatBan(int namXuatBan) { this.namXuatBan = namXuatBan; }
    public void setSoLuongTrongKho(int soLuong) { this.soLuongTrongKho = soLuong; }

    // Kiểm tra còn hàng trong kho
    public boolean conTrongKho() {
        return soLuongTrongKho > 0;
    }

    // Giảm số lượng kho khi mượn
    public void giamSoLuong() {
        if (soLuongTrongKho > 0) {
            soLuongTrongKho--;
        }
    }

    // Tăng số lượng kho khi trả
    public void tangSoLuong() {
        soLuongTrongKho++;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%d) | Kho: %d",
                maSach, tenSach, tacGia, namXuatBan, soLuongTrongKho);
    }
}
