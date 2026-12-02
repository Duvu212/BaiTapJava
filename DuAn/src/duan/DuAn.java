package duan;

import java.time.LocalDate;

public abstract class DuAn {
    private String maDuAn;
    private String tenDuAn;
    private double kinhPhi;
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;

    public DuAn(String maDuAn, String tenDuAn, double kinhPhi,
                LocalDate ngayBatDau, LocalDate ngayKetThuc) {
        if (kinhPhi < 0) {
            throw new IllegalArgumentException("Kinh phi khong duoc am!");
        }
        if (!kiemTraThoiGian(ngayBatDau, ngayKetThuc)) {
            throw new IllegalArgumentException("Ngay ket thuc phai sau hoac bang ngay bat dau!");
        }
        this.maDuAn = maDuAn;
        this.tenDuAn = tenDuAn;
        this.kinhPhi = kinhPhi;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
    }

    protected boolean kiemTraThoiGian(LocalDate batDau, LocalDate ketThuc) {
        if (batDau == null || ketThuc == null) {
            return false;
        }
        return !ketThuc.isBefore(batDau);
    }

    public String getMaDuAn() {
        return maDuAn;
    }

    public void setMaDuAn(String maDuAn) {
        this.maDuAn = maDuAn;
    }

    public String getTenDuAn() {
        return tenDuAn;
    }

    public void setTenDuAn(String tenDuAn) {
        this.tenDuAn = tenDuAn;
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

    public abstract double tinhTongChiPhi();

    @Override
    public String toString() {
        return "DuAn{maDuAn='" + maDuAn + "', tenDuAn='" + tenDuAn + "', kinhPhi=" + kinhPhi
                + ", ngayBatDau=" + ngayBatDau + ", ngayKetThuc=" + ngayKetThuc + "}";
    }
}