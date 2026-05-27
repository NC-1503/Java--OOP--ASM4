package library;

import java.util.ArrayList;
import java.util.List;

// Yêu cầu 6: Lớp Library quản lý một danh sách Book và một danh sách Reader
public class Library {
    private List<Book> danhSachSach;
    private List<Reader> danhSachDocGia;
    private List<BorrowSlip> danhSachPhieuMuon;
    private int soPhieuTiepTheo;

    public Library() {
        this.danhSachSach = new ArrayList<>();
        this.danhSachDocGia = new ArrayList<>();
        this.danhSachPhieuMuon = new ArrayList<>();
        this.soPhieuTiepTheo = 1;
    }

    // ===== QUẢN LÝ SÁCH =====

    // Yêu cầu 6: phương thức thêm sách
    public void themSach(Book sach) {
        danhSachSach.add(sach);
    }

    public Book timSachTheoMa(String maSach) {
        for (Book s : danhSachSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) return s;
        }
        return null;
    }

    public List<Book> timKiemSach(String tuKhoa) {
        List<Book> ketQua = new ArrayList<>();
        String kw = tuKhoa.toLowerCase();
        for (Book s : danhSachSach) {
            if (s.getTenSach().toLowerCase().contains(kw)
                    || s.getTacGia().toLowerCase().contains(kw)) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    // ===== QUẢN LÝ ĐỘC GIẢ =====

    // Yêu cầu 6: phương thức thêm độc giả (nhận Reader — đa hình cho cả Student lẫn Lecturer)
    public void themDocGia(Reader docGia) {
        danhSachDocGia.add(docGia);
    }

    public Reader timDocGiaTheoMa(String maDocGia) {
        for (Reader dg : danhSachDocGia) {
            if (dg.getMaDocGia().equalsIgnoreCase(maDocGia)) return dg;
        }
        return null;
    }

    // ===== MƯỢN SÁCH =====

    public boolean muonSach(Reader docGia, Book sach, int ngayMuon, int ngayHenTra) {
        if (!sach.conTrongKho()) {
            System.out.println("❌ Mượn thất bại: Sách \"" + sach.getTenSach() + "\" hết hàng trong kho.");
            return false;
        }

        // Dùng getMaxBorrow() — đa hình: Student=3, Lecturer=5
        if (!docGia.coTheMuonThem()) {
            System.out.printf("❌ Mượn thất bại: %s đã mượn tối đa %d cuốn cùng lúc.%n",
                    docGia.getHoTen(), docGia.getMaxBorrow());
            return false;
        }

        String maPhieu = String.format("PM%04d", soPhieuTiepTheo++);
        BorrowSlip phieu = new BorrowSlip(maPhieu, docGia, sach, ngayMuon, ngayHenTra);

        sach.giamSoLuong();
        docGia.themPhieuMuon(phieu);
        danhSachPhieuMuon.add(phieu);

        System.out.printf("✅ Mượn thành công! Phiếu: %s | %s mượn \"%s\" | Hẹn trả ngày: %d%n",
                maPhieu, docGia.getHoTen(), sach.getTenSach(), ngayHenTra);
        return true;
    }

    // ===== TRẢ SÁCH =====

    public void traSach(String maPhieu, int ngayTraThucTe) {
        BorrowSlip phieu = timPhieuTheoMa(maPhieu);
        if (phieu == null) {
            System.out.println("❌ Không tìm thấy phiếu mượn: " + maPhieu);
            return;
        }
        if (phieu.isDaTra()) {
            System.out.println("❌ Phiếu " + maPhieu + " đã được trả trước đó.");
            return;
        }

        phieu.setNgayTraThucTe(ngayTraThucTe);
        phieu.setDaTra(true);
        phieu.getSach().tangSoLuong();

        long tienPhat = phieu.tinhTienPhat(ngayTraThucTe);
        int soNgayTre = phieu.tinhSoNgayTre(ngayTraThucTe);

        System.out.printf("✅ Trả sách thành công! Phiếu: %s | Sách: \"%s\"%n",
                maPhieu, phieu.getSach().getTenSach());

        if (soNgayTre > 0) {
            System.out.printf("   ⚠️  Trễ hạn %d ngày → Tiền phạt: %d ngày × 5.000 VND = %,d VND%n",
                    soNgayTre, soNgayTre, tienPhat);
        } else {
            System.out.println("   Trả đúng hạn. Không có tiền phạt.");
        }
    }

    // ===== PHIẾU QUÁ HẠN =====

    public List<BorrowSlip> danhSachPhieuQuaHan(int ngayHienTai) {
        List<BorrowSlip> ketQua = new ArrayList<>();
        for (BorrowSlip phieu : danhSachPhieuMuon) {
            if (phieu.kiemTraQuaHan(ngayHienTai)) {
                ketQua.add(phieu);
            }
        }
        return ketQua;
    }

    public void inDanhSachPhieuQuaHan(int ngayHienTai) {
        List<BorrowSlip> dsQuaHan = danhSachPhieuQuaHan(ngayHienTai);
        System.out.println("\n===== DANH SÁCH PHIẾU MƯỢN QUÁ HẠN (Ngày hiện tại: " + ngayHienTai + ") =====");
        if (dsQuaHan.isEmpty()) {
            System.out.println("Không có phiếu mượn quá hạn.");
        } else {
            for (BorrowSlip phieu : dsQuaHan) {
                int soNgayTre = phieu.tinhSoNgayTre(ngayHienTai);
                long tienPhat = phieu.tinhTienPhat(ngayHienTai);
                System.out.printf("  %s | Trễ: %d ngày | Phạt tạm tính: %,d VND%n",
                        phieu, soNgayTre, tienPhat);
            }
        }
    }

    // ===== THỐNG KÊ =====

    public void thongKe() {
        System.out.println("\n===== THỐNG KÊ =====");

        Book sachMuonNhieu = null;
        int maxMuon = -1;
        for (Book sach : danhSachSach) {
            int soLanMuon = demSoLanMuon(sach);
            if (soLanMuon > maxMuon) {
                maxMuon = soLanMuon;
                sachMuonNhieu = sach;
            }
        }
        if (sachMuonNhieu != null) {
            System.out.printf("📚 Sách mượn nhiều nhất: \"%s\" (%d lần)%n",
                    sachMuonNhieu.getTenSach(), maxMuon);
        }

        Reader docGiaMuonNhieu = null;
        int maxDocGia = -1;
        for (Reader dg : danhSachDocGia) {
            int tongPhieu = dg.getDanhSachPhieuMuon().size();
            if (tongPhieu > maxDocGia) {
                maxDocGia = tongPhieu;
                docGiaMuonNhieu = dg;
            }
        }
        if (docGiaMuonNhieu != null) {
            System.out.printf("👤 Độc giả mượn nhiều nhất: %s (%d lần)%n",
                    docGiaMuonNhieu.getHoTen(), maxDocGia);
        }
    }

    private int demSoLanMuon(Book sach) {
        int count = 0;
        for (BorrowSlip phieu : danhSachPhieuMuon) {
            if (phieu.getSach().getMaSach().equals(sach.getMaSach())) {
                count++;
            }
        }
        return count;
    }

    private BorrowSlip timPhieuTheoMa(String maPhieu) {
        for (BorrowSlip phieu : danhSachPhieuMuon) {
            if (phieu.getMaPhieu().equalsIgnoreCase(maPhieu)) return phieu;
        }
        return null;
    }

    // ===== IN DANH SÁCH =====

    // Yêu cầu 6: phương thức in danh sách sách
    public void inDanhSachSach() {
        System.out.println("\n===== DANH SÁCH SÁCH =====");
        for (Book s : danhSachSach) System.out.println("  " + s);
    }

    // Yêu cầu 6: phương thức in danh sách độc giả
    public void inDanhSachDocGia() {
        System.out.println("\n===== DANH SÁCH ĐỘC GIẢ =====");
        for (Reader dg : danhSachDocGia) System.out.println("  " + dg);
    }

    public List<Book> getDanhSachSach() { return danhSachSach; }
    public List<Reader> getDanhSachDocGia() { return danhSachDocGia; }
    public List<BorrowSlip> getDanhSachPhieuMuon() { return danhSachPhieuMuon; }
}
