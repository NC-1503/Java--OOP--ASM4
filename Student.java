package library;

// Yêu cầu 2: Lớp con Student kế thừa Reader bằng extends
public class Student extends Reader {

    private String maSinhVien;

    public Student(String maDocGia, String hoTen, String email, String maSinhVien) {
        // Yêu cầu 2: gọi super(...) đúng cách ở dòng đầu constructor
        super(maDocGia, hoTen, email);
        this.maSinhVien = maSinhVien;
    }

    public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }

    // Yêu cầu 3: Student ghi đè getMaxBorrow() trả về 3
    @Override
    public int getMaxBorrow() {
        return 3;
    }

    // Yêu cầu 4: mở rộng bằng super.toString() + phần riêng (loại thẻ)
    @Override
    public String toString() {
        return super.toString() + " | Thẻ: Sinh viên (MSV: " + maSinhVien + ")";
    }
}
