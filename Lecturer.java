package library;

// Yêu cầu 2: Lớp con Lecturer kế thừa Reader bằng extends
public class Lecturer extends Reader {

    private String boMon;

    public Lecturer(String maDocGia, String hoTen, String email, String boMon) {
        // Yêu cầu 2: gọi super(...) đúng cách ở dòng đầu constructor
        super(maDocGia, hoTen, email);
        this.boMon = boMon;
    }

    public String getBoMon() { return boMon; }
    public void setBoMon(String boMon) { this.boMon = boMon; }

    // Yêu cầu 3: Lecturer ghi đè getMaxBorrow() trả về 5
    @Override
    public int getMaxBorrow() {
        return 5;
    }

    // Yêu cầu 4: mở rộng bằng super.toString() + phần riêng (loại thẻ)
    @Override
    public String toString() {
        return super.toString() + " | Thẻ: Giảng viên (Bộ môn: " + boMon + ")";
    }
}
