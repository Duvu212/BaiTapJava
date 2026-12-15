package TH2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class DuAn implements IAction {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String maDuAn;
    private String tenDuAn;
    private double kinhPhi;
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;

    public DuAn(String maDuAn, String tenDuAn, double kinhPhi,
                LocalDate ngayBatDau, LocalDate ngayKetThuc) {
        setMaDuAn(maDuAn);
        setTenDuAn(tenDuAn);
        setKinhPhi(kinhPhi);
        if (!kiemTraThoiGian(ngayBatDau, ngayKetThuc)) {
            throw new IllegalArgumentException("Ngay ket thuc phai sau hoac bang ngay bat dau!");
        }
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
    }

    protected boolean kiemTraThoiGian(LocalDate batDau, LocalDate ketThuc) {
        if (batDau == null || ketThuc == null) {
            return false;
        }
        return !ketThuc.isBefore(batDau);
    }

    protected String formatDate(LocalDate date) {
        return date == null ? "" : date.format(DATE_FORMATTER);
    }

    @Override
    public boolean kiemTraHopLe() {
        return maDuAn != null && !maDuAn.trim().isEmpty()
                && tenDuAn != null && !tenDuAn.trim().isEmpty()
                && kinhPhi >= 0
                && kiemTraThoiGian(ngayBatDau, ngayKetThuc);
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    public String getMaDuAn() {
        return maDuAn;
    }

    public void setMaDuAn(String maDuAn) {
        if (maDuAn == null || maDuAn.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma du an khong duoc de trong!");
        }
        this.maDuAn = maDuAn.trim();
    }

    public String getTenDuAn() {
        return tenDuAn;
    }

    public void setTenDuAn(String tenDuAn) {
        if (tenDuAn == null || tenDuAn.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten du an khong duoc de trong!");
        }
        this.tenDuAn = tenDuAn.trim();
    }

    public double getKinhPhi() {
        return kinhPhi;
    }

    public void setKinhPhi(double kinhPhi) {
        if (kinhPhi < 0) {
            throw new IllegalArgumentException("Kinh phi khong duoc am!");
        }
        this.kinhPhi = kinhPhi;
    }

    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(LocalDate ngayBatDau) {
        if (ngayBatDau == null) {
            throw new IllegalArgumentException("Ngay bat dau khong duoc rong!");
        }
        if (this.ngayKetThuc != null && ngayBatDau.isAfter(this.ngayKetThuc)) {
            throw new IllegalArgumentException("Ngay bat dau khong duoc lon hon ngay ket thuc!");
        }
        this.ngayBatDau = ngayBatDau;
    }

    public LocalDate getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(LocalDate ngayKetThuc) {
        if (ngayKetThuc == null) {
            throw new IllegalArgumentException("Ngay ket thuc khong duoc rong!");
        }
        if (this.ngayBatDau != null && ngayKetThuc.isBefore(this.ngayBatDau)) {
            throw new IllegalArgumentException("Ngay ket thuc khong duoc nho hon ngay bat dau!");
        }
        this.ngayKetThuc = ngayKetThuc;
    }

    @Override
    public abstract double tinhTongChiPhi();

    @Override
    public String toString() {
        return maDuAn + " - " + tenDuAn + " | " + formatDate(ngayBatDau) + " -> " + formatDate(ngayKetThuc);
    }
}