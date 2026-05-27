package library;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String maDocGia;
    private String hoTen;
    private String email;
    private List<BorrowSlip> danhSachPhieuMuon;

    public Reader(String maDocGia, String hoTen, String email) {
        this.maDocGia = maDocGia;
        this.hoTen = hoTen;
        this.email = email;
        this.danhSachPhieuMuon = new ArrayList<>();
    }

    // Getters
    public String getMaDocGia() { return maDocGia; }
    public String getHoTen() { return hoTen; }
    public String getEmail() { return email; }
    public List<BorrowSlip> getDanhSachPhieuMuon() { return danhSachPhieuMuon; }

    // Setters
    public void setMaDocGia(String maDocGia) { this.maDocGia = maDocGia; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public void setEmail(String email) { this.email = email; }

    // Yêu cầu 3: Trả về 0 (giá trị mặc định), lớp con sẽ ghi đè
    public int getMaxBorrow() {
        return 0;
    }

    // Đếm số sách đang mượn (chưa trả)
    public int soSachDangMuon() {
        int count = 0;
        for (BorrowSlip phieu : danhSachPhieuMuon) {
            if (!phieu.isDaTra()) {
                count++;
            }
        }
        return count;
    }

    // Kiểm tra còn được mượn thêm không
    public boolean coTheMuonThem() {
        return soSachDangMuon() < getMaxBorrow();
    }

    // Thêm phiếu mượn vào danh sách
    public void themPhieuMuon(BorrowSlip phieu) {
        danhSachPhieuMuon.add(phieu);
    }

    // Yêu cầu 4: ghi đè toString() để hiển thị thông tin độc giả
    @Override
    public String toString() {
        return String.format("[%s] %s | %s | Đang mượn: %d/%d",
                maDocGia, hoTen, email,
                soSachDangMuon(), getMaxBorrow());
    }
}
