package TH2;

import static common.Format.*;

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
            throw new IllegalArgumentException("Ngày kết thúc phải sau hoặc bằng ngày bắt đầu!");
        }
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
    }

    protected final boolean kiemTraThoiGian(LocalDate batDau, LocalDate ketThuc) {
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

    public final void setMaDuAn(String maDuAn) {
        this.maDuAn = text(maDuAn, "Mã dự án");
    }

    public String getTenDuAn() {
        return tenDuAn;
    }

    public final void setTenDuAn(String tenDuAn) {
        this.tenDuAn = text(tenDuAn, "Tên dự án");
    }

    public double getKinhPhi() {
        return kinhPhi;
    }

    public final void setKinhPhi(double kinhPhi) {
        if (!Double.isFinite(kinhPhi) || kinhPhi < 0) {
            throw new IllegalArgumentException("Kinh phí không được âm!");
        }
        this.kinhPhi = kinhPhi;
    }

    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public final void setNgayBatDau(LocalDate ngayBatDau) {
        if (ngayBatDau == null) {
            throw new IllegalArgumentException("Ngày bắt đầu không được trống!");
        }
        if (this.ngayKetThuc != null && ngayBatDau.isAfter(this.ngayKetThuc)) {
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc!");
        }
        this.ngayBatDau = ngayBatDau;
    }

    public LocalDate getNgayKetThuc() {
        return ngayKetThuc;
    }

    public final void setNgayKetThuc(LocalDate ngayKetThuc) {
        if (ngayKetThuc == null) {
            throw new IllegalArgumentException("Ngày kết thúc không được trống!");
        }
        if (this.ngayBatDau != null && ngayKetThuc.isBefore(this.ngayBatDau)) {
            throw new IllegalArgumentException("Ngày kết thúc không được trước ngày bắt đầu!");
        }
        this.ngayKetThuc = ngayKetThuc;
    }

    @Override
    public abstract double tinhTongChiPhi();

    @Override
    public String toString() {
        return maDuAn + " | " + tenDuAn
                + "\n  Thời gian       " + formatDate(ngayBatDau) + " đến " + formatDate(ngayKetThuc)
                + "\n  Kinh phí gốc    " + money(kinhPhi);
    }
}
