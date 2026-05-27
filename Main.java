package library;

import java.util.List;
import java.util.Scanner;

// Yêu cầu 7: Lớp Main dựng vài Book, vài Student và Lecturer, thêm vào Library và in ra kiểm chứng
public class Main {
    private static Library library = new Library();
    private static Librarian thuThu = new Librarian("TT001", "Nguyễn Văn An");
    private static int ngayHienTai = 100;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        khoiTaoDuLieuMau();
        boolean chay = true;

        while (chay) {
            inMenu();
            System.out.print("Chọn chức năng: ");
            String luaChon = scanner.nextLine().trim();

            switch (luaChon) {
                case "1": muonSach(); break;
                case "2": traSach(); break;
                case "3": timKiemSach(); break;
                case "4": xemPhieuQuaHan(); break;
                case "5": library.inDanhSachSach(); break;
                case "6": library.inDanhSachDocGia(); break;
                case "7": library.thongKe(); break;
                case "8": datNgayHienTai(); break;
                case "0": chay = false; System.out.println("Thoát hệ thống."); break;
                default: System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
            }
        }
        scanner.close();
    }

    private static void inMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  HỆ THỐNG QUẢN LÝ THƯ VIỆN TRƯỜNG   ║");
        System.out.printf( "║  Thủ thư: %-26s ║%n", thuThu.getHoTen());
        System.out.printf( "║  Ngày hiện tại: %-21d ║%n", ngayHienTai);
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Mượn sách                        ║");
        System.out.println("║  2. Trả sách                         ║");
        System.out.println("║  3. Tìm kiếm sách                    ║");
        System.out.println("║  4. Xem phiếu mượn quá hạn           ║");
        System.out.println("║  5. Danh sách sách                   ║");
        System.out.println("║  6. Danh sách độc giả                ║");
        System.out.println("║  7. Thống kê                         ║");
        System.out.println("║  8. Đặt ngày hiện tại                ║");
        System.out.println("║  0. Thoát                            ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private static void muonSach() {
        System.out.println("\n--- MƯỢN SÁCH ---");
        System.out.print("Mã độc giả: ");
        String maDG = scanner.nextLine().trim();
        Reader docGia = library.timDocGiaTheoMa(maDG);
        if (docGia == null) {
            System.out.println("Không tìm thấy độc giả: " + maDG);
            return;
        }

        System.out.print("Mã sách: ");
        String maSach = scanner.nextLine().trim();
        Book sach = library.timSachTheoMa(maSach);
        if (sach == null) {
            System.out.println("Không tìm thấy sách: " + maSach);
            return;
        }

        System.out.print("Ngày hẹn trả (số nguyên, hiện tại là " + ngayHienTai + "): ");
        int ngayHenTra;
        try {
            ngayHenTra = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ngày không hợp lệ.");
            return;
        }

        library.muonSach(docGia, sach, ngayHienTai, ngayHenTra);
    }

    private static void traSach() {
        System.out.println("\n--- TRẢ SÁCH ---");
        System.out.print("Mã phiếu mượn: ");
        String maPhieu = scanner.nextLine().trim();
        System.out.print("Ngày trả thực tế (hiện tại là " + ngayHienTai + "): ");
        int ngayTra;
        try {
            ngayTra = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ngày không hợp lệ.");
            return;
        }
        library.traSach(maPhieu, ngayTra);
    }

    private static void timKiemSach() {
        System.out.println("\n--- TÌM KIẾM SÁCH ---");
        System.out.print("Nhập từ khóa (tên hoặc tác giả): ");
        String tuKhoa = scanner.nextLine().trim();
        List<Book> ketQua = library.timKiemSach(tuKhoa);
        if (ketQua.isEmpty()) {
            System.out.println("Không tìm thấy sách phù hợp với: \"" + tuKhoa + "\"");
        } else {
            System.out.println("Tìm thấy " + ketQua.size() + " kết quả:");
            for (Book s : ketQua) System.out.println("  " + s);
        }
    }

    private static void xemPhieuQuaHan() {
        System.out.print("Nhập ngày kiểm tra (Enter để dùng ngày hiện tại " + ngayHienTai + "): ");
        String nhap = scanner.nextLine().trim();
        int ngayKT = nhap.isEmpty() ? ngayHienTai : Integer.parseInt(nhap);
        library.inDanhSachPhieuQuaHan(ngayKT);
    }

    private static void datNgayHienTai() {
        System.out.print("Nhập ngày hiện tại mới: ");
        try {
            ngayHienTai = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("Đã cập nhật ngày hiện tại thành: " + ngayHienTai);
        } catch (NumberFormatException e) {
            System.out.println("Ngày không hợp lệ.");
        }
    }

    // Yêu cầu 7: Khởi tạo dữ liệu mẫu với Student và Lecturer để kiểm chứng kế thừa
    private static void khoiTaoDuLieuMau() {
        // Yêu cầu 5: Thêm vài Book
        library.themSach(new Book("S001", "Lập trình Java cơ bản", "Nguyễn Thành Nam", 2020, 3));
        library.themSach(new Book("S002", "Cấu trúc dữ liệu và giải thuật", "Trần Minh Châu", 2019, 2));
        library.themSach(new Book("S003", "Hướng đối tượng với Java", "Nguyễn Thành Nam", 2021, 1));
        library.themSach(new Book("S004", "Cơ sở dữ liệu", "Lê Hoàng Anh", 2018, 4));
        library.themSach(new Book("S005", "Nhập môn trí tuệ nhân tạo", "Phạm Hữu Khang", 2022, 2));

        // Yêu cầu 7: Tạo Student và Lecturer, thêm vào Library
        Student sv1 = new Student("DG001", "Trần Văn Bình", "binh@sv.edu.vn", "21IT001");
        Student sv2 = new Student("DG002", "Lê Thị Hoa", "hoa@sv.edu.vn", "21IT002");
        Lecturer gv1 = new Lecturer("DG003", "PGS. Nguyễn Minh Đức", "duc@gv.edu.vn", "Công nghệ phần mềm");

        library.themDocGia(sv1);
        library.themDocGia(sv2);
        library.themDocGia(gv1);

        // Yêu cầu 7: In ra để kiểm chứng kế thừa hoạt động
        System.out.println("\n========== KIỂM CHỨNG KẾ THỪA ==========");
        System.out.println("--- toString() đa hình ---");
        // Reader ref trỏ đến Student → gọi Student.toString()
        Reader r1 = sv1;
        Reader r2 = gv1;
        System.out.println("sv1 (qua Reader ref): " + r1);
        System.out.println("gv1 (qua Reader ref): " + r2);

        System.out.println("\n--- getMaxBorrow() đa hình ---");
        System.out.println("sv1.getMaxBorrow() = " + sv1.getMaxBorrow() + "  (Student → 3)");
        System.out.println("gv1.getMaxBorrow() = " + gv1.getMaxBorrow() + "  (Lecturer → 5)");

        System.out.println("\n--- instanceof kiểm tra kiểu ---");
        System.out.println("sv1 instanceof Reader   : " + (sv1 instanceof Reader));
        System.out.println("sv1 instanceof Student  : " + (sv1 instanceof Student));
        System.out.println("gv1 instanceof Lecturer : " + (gv1 instanceof Lecturer));
        System.out.println("gv1 instanceof Reader   : " + (gv1 instanceof Reader));
        System.out.println("==========================================\n");

        // Thêm vài phiếu mượn mẫu
        Book s1 = library.timSachTheoMa("S001");
        library.muonSach(sv1, s1, 80, 94);   // quá hạn (ngayHienTai=100)

        Book s2 = library.timSachTheoMa("S002");
        library.muonSach(sv2, s2, 95, 110);

        System.out.println("\n[Dữ liệu mẫu đã được khởi tạo]");
    }
}
