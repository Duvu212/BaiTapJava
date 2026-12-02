package TH2;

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

    public void setCongNgheChinh(String congNgheChinh) {
        if (congNgheChinh == null || congNgheChinh.trim().isEmpty()) {
            throw new IllegalArgumentException("Cong nghe chinh khong duoc de trong!");
        }
        this.congNgheChinh = congNgheChinh.trim();
    }

    public int getSoLuongDev() {
        return soLuongDev;
    }

    public void setSoLuongDev(int soLuongDev) {
        if (soLuongDev < 0) {
            throw new IllegalArgumentException("So luong lap trinh vien khong duoc am!");
        }
        this.soLuongDev = soLuongDev;
    }

    public double getChiPhiLicense() {
        return chiPhiLicense;
    }

    public void setChiPhiLicense(double chiPhiLicense) {
        if (chiPhiLicense < 0) {
            throw new IllegalArgumentException("Chi phi ban quyen khong duoc am!");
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
    public void hienThiThongTin() {
        System.out.printf("[Phan Mem] %s - %s | %s -> %s | Tong chi phi: %,.0f VND%n",
                getMaDuAn(), getTenDuAn(), formatDate(getNgayBatDau()), formatDate(getNgayKetThuc()), tinhTongChiPhi());
    }

    @Override
    public String toString() {
        return "[Phan Mem] " + getMaDuAn() + " - " + getTenDuAn()
                + " | " + formatDate(getNgayBatDau()) + " -> " + formatDate(getNgayKetThuc())
                + " | Tong chi phi: " + String.format("%,.0f", tinhTongChiPhi()) + " VND";
    }
}