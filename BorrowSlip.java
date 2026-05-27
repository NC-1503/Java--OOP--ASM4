package library;

public class BorrowSlip {
    private static final int PHI_PHAT_MOI_NGAY = 5000;

    private String maPhieu;
    private Reader docGia;
    private Book sach;
    private int ngayMuon;   // dùng số nguyên "số ngày" để đơn giản hóa
    private int ngayHenTra;
    private int ngayTraThucTe; // -1 nếu chưa trả
    private boolean daTra;

    public BorrowSlip(String maPhieu, Reader docGia, Book sach, int ngayMuon, int ngayHenTra) {
        this.maPhieu = maPhieu;
        this.docGia = docGia;
        this.sach = sach;
        this.ngayMuon = ngayMuon;
        this.ngayHenTra = ngayHenTra;
        this.ngayTraThucTe = -1;
        this.daTra = false;
    }

    // Getters
    public String getMaPhieu() { return maPhieu; }
    public Reader getDocGia() { return docGia; }
    public Book getSach() { return sach; }
    public int getNgayMuon() { return ngayMuon; }
    public int getNgayHenTra() { return ngayHenTra; }
    public int getNgayTraThucTe() { return ngayTraThucTe; }
    public boolean isDaTra() { return daTra; }

    // Setters
    public void setNgayTraThucTe(int ngay) { this.ngayTraThucTe = ngay; }
    public void setDaTra(boolean daTra) { this.daTra = daTra; }

    // Tính số ngày trễ (0 nếu không trễ, chỉ gọi khi đã có ngayTraThucTe)
    public int tinhSoNgayTre(int ngayHienTai) {
        int ngayKiemTra = daTra ? ngayTraThucTe : ngayHienTai;
        int soNgayTre = ngayKiemTra - ngayHenTra;
        return soNgayTre > 0 ? soNgayTre : 0;
    }

    // Tính tiền phạt
    public long tinhTienPhat(int ngayHienTai) {
        return (long) tinhSoNgayTre(ngayHienTai) * PHI_PHAT_MOI_NGAY;
    }

    // Kiểm tra quá hạn (dùng cho phiếu chưa trả)
    public boolean kiemTraQuaHan(int ngayHienTai) {
        return !daTra && ngayHienTai > ngayHenTra;
    }

    @Override
    public String toString() {
        String trangThai = daTra ? "Đã trả (ngày " + ngayTraThucTe + ")" : "Chưa trả";
        return String.format("Phiếu [%s] | Độc giả: %s | Sách: %s | Mượn: %d | Hẹn trả: %d | %s",
                maPhieu, docGia.getHoTen(), sach.getTenSach(),
                ngayMuon, ngayHenTra, trangThai);
    }
}
