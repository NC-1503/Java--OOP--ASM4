package library;

public enum ReaderType {
    SINH_VIEN(3),
    GIANG_VIEN(5);

    private final int gioiHanMuon;

    ReaderType(int gioiHanMuon) {
        this.gioiHanMuon = gioiHanMuon;
    }

    public int getGioiHanMuon() {
        return gioiHanMuon;
    }
}
