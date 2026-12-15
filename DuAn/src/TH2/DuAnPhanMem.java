package TH2;

import static common.Format.*;

import java.time.LocalDate;

public class DuAnPhanMem extends DuAn {
    private String congNgheChinh;
    private int soLuongDev;
    private double chiPhiLicense;

    public DuAnPhanMem(String maDuAn, String tenDuAn, double kinhPhi,
                       LocalDate ngayBatDau, LocalDate ngayKetThuc,
                       String congNgheChinh, int soLuongDev, double chiPhiLicense) {
        super(maDuAn, tenDuAn, kinhPhi, ngayBatDau, ngayKetThuc);
        setCongNgheChinh(congNgheChinh);
        setSoLuongDev(soLuongDev);
        setChiPhiLicense(chiPhiLicense);
    }

    public String getCongNgheChinh() {
        return congNgheChinh;
    }

    public final void setCongNgheChinh(String congNgheChinh) {
        this.congNgheChinh = text(congNgheChinh, "Công nghệ");
    }

    public int getSoLuongDev() {
        return soLuongDev;
    }

    public final void setSoLuongDev(int soLuongDev) {
        if (soLuongDev < 0) {
            throw new IllegalArgumentException("Số lập trình viên không được âm!");
        }
        this.soLuongDev = soLuongDev;
    }

    public double getChiPhiLicense() {
        return chiPhiLicense;
    }

    public final void setChiPhiLicense(double chiPhiLicense) {
        if (!Double.isFinite(chiPhiLicense) || chiPhiLicense < 0) {
            throw new IllegalArgumentException("Phí bản quyền không được âm!");
        }
        this.chiPhiLicense = chiPhiLicense;
    }

    @Override
    public boolean kiemTraHopLe() {
        return super.kiemTraHopLe()
                && congNgheChinh != null && !congNgheChinh.isEmpty()
                && soLuongDev >= 0
                && chiPhiLicense >= 0;
    }

    @Override
    public double tinhTongChiPhi() {
        return getKinhPhi() + chiPhiLicense;
    }

    @Override
    public String toString() {
        return "[PHẦN MỀM] " + super.toString()
                + "\n  Công nghệ       " + congNgheChinh + " | " + number(soLuongDev) + " lập trình viên"
                + "\n  Phí bản quyền   " + money(chiPhiLicense)
                + "\n  TỔNG CHI PHÍ    " + money(tinhTongChiPhi());
    }
}
