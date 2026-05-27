package library;

public class Fine {
    private static final int PHI_PHAT_MOI_NGAY = 5000;

    private BorrowSlip phieuMuon;
    private int soNgayTre;
    private long soTien;

    public Fine(BorrowSlip phieuMuon, int ngayHienTai) {
        this.phieuMuon = phieuMuon;
        this.soNgayTre = phieuMuon.tinhSoNgayTre(ngayHienTai);
        this.soTien = (long) soNgayTre * PHI_PHAT_MOI_NGAY;
    }

    public BorrowSlip getPhieuMuon() { return phieuMuon; }
    public int getSoNgayTre() { return soNgayTre; }
    public long getSoTien() { return soTien; }

    public void inThongBaoTienPhat() {
        if (soNgayTre > 0) {
            System.out.printf("Tiền phạt: %d ngày trễ × 5.000 VND = %,d VND%n",
                    soNgayTre, soTien);
        } else {
            System.out.println("Không có tiền phạt.");
        }
    }
}
