package library;

public class Librarian {
    private String maThuThu;
    private String hoTen;

    public Librarian(String maThuThu, String hoTen) {
        this.maThuThu = maThuThu;
        this.hoTen = hoTen;
    }

    public String getMaThuThu() { return maThuThu; }
    public String getHoTen() { return hoTen; }
    public void setMaThuThu(String maThuThu) { this.maThuThu = maThuThu; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    // Tạo phiếu mượn cho độc giả (nghiệp vụ chính, ràng buộc nằm trong Library)
    public BorrowSlip taoPhieuMuon(String maPhieu, Reader docGia, Book sach,
                                    int ngayMuon, int ngayHenTra) {
        BorrowSlip phieu = new BorrowSlip(maPhieu, docGia, sach, ngayMuon, ngayHenTra);
        return phieu;
    }

    @Override
    public String toString() {
        return String.format("Thủ thư [%s] %s", maThuThu, hoTen);
    }
}
