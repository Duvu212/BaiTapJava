package th3;

import static common.Format.*;

import java.io.Serializable;

public abstract class DuAn implements Serializable {
    private static final long serialVersionUID = 1L;

    private String maDuAn;
    private String tenDuAn;
    private double kinhPhi;
    private String ngayBatDau;
    private String ngayKetThuc;

    public DuAn(String maDuAn, String tenDuAn, double kinhPhi, String ngayBatDau, String ngayKetThuc) {
        setMaDuAn(maDuAn);
        setTenDuAn(tenDuAn);
        setKinhPhi(kinhPhi);
        setNgayBatDau(ngayBatDau);
        setNgayKetThuc(ngayKetThuc);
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
            throw new IllegalArgumentException("Kinh phí phải >= 0.");
        }
        this.kinhPhi = kinhPhi;
    }

    public String getNgayBatDau() {
        return ngayBatDau;
    }

    public final void setNgayBatDau(String ngayBatDau) {
        var d = date(ngayBatDau);
        if (ngayKetThuc != null && d.isAfter(date(ngayKetThuc)))
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc.");
        this.ngayBatDau = d.format(DATE);
    }

    public String getNgayKetThuc() {
        return ngayKetThuc;
    }

    public final void setNgayKetThuc(String ngayKetThuc) {
        var d = date(ngayKetThuc);
        if (ngayBatDau != null && d.isBefore(date(ngayBatDau)))
            throw new IllegalArgumentException("Ngày kết thúc không được trước ngày bắt đầu.");
        this.ngayKetThuc = d.format(DATE);
    }

    // Chuyển đổi đối tượng sang 1 dòng dữ liệu văn bản (dùng ký tự '|' làm dấu phân cách)
    public abstract String toDataString();

    public abstract double tinhTongChiPhi();

    @Override
    public String toString() {
        return maDuAn + " | " + tenDuAn
                + "\n  Thời gian       " + ngayBatDau + " đến " + ngayKetThuc
                + "\n  Kinh phí gốc    " + money(kinhPhi);
    }
}
