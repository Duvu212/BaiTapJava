package TH2;

import java.time.LocalDate;

public class DuAnXayDung extends DuAn {
    private String diaDiemThiCong;
    private double dienTichM2;
    private double phiVatLieu;

    public DuAnXayDung(String maDuAn, String tenDuAn, double kinhPhi,
                       LocalDate ngayBatDau, LocalDate ngayKetThuc,
                       String diaDiemThiCong, double dienTichM2, double phiVatLieu) {
        super(maDuAn, tenDuAn, kinhPhi, ngayBatDau, ngayKetThuc);
        setDiaDiemThiCong(diaDiemThiCong);
        setDienTichM2(dienTichM2);
        setPhiVatLieu(phiVatLieu);
    }

    public String getDiaDiemThiCong() {
        return diaDiemThiCong;
    }

    public void setDiaDiemThiCong(String diaDiemThiCong) {
        if (diaDiemThiCong == null || diaDiemThiCong.trim().isEmpty()) {
            throw new IllegalArgumentException("Dia diem thi cong khong duoc de trong!");
        }
        this.diaDiemThiCong = diaDiemThiCong.trim();
    }

    public double getDienTichM2() {
        return dienTichM2;
    }

    public void setDienTichM2(double dienTichM2) {
        if (dienTichM2 <= 0) {
            throw new IllegalArgumentException("Dien tich phai lon hon 0!");
        }
        this.dienTichM2 = dienTichM2;
    }

    public double getPhiVatLieu() {
        return phiVatLieu;
    }

    public void setPhiVatLieu(double phiVatLieu) {
        if (phiVatLieu < 0) {
            throw new IllegalArgumentException("Phi vat lieu khong duoc am!");
        }
        this.phiVatLieu = phiVatLieu;
    }

    @Override
    public boolean kiemTraHopLe() {
        return super.kiemTraHopLe()
                && diaDiemThiCong != null && !diaDiemThiCong.isEmpty()
                && dienTichM2 > 0
                && phiVatLieu >= 0;
    }

    @Override
    public double tinhTongChiPhi() {
        return getKinhPhi() + phiVatLieu;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[Xay Dung] %s - %s | %s -> %s | Tong chi phi: %,.0f VND%n",
                getMaDuAn(), getTenDuAn(), formatDate(getNgayBatDau()), formatDate(getNgayKetThuc()), tinhTongChiPhi());
    }

    @Override
    public String toString() {
        return "[Xay Dung] " + getMaDuAn() + " - " + getTenDuAn()
                + " | " + formatDate(getNgayBatDau()) + " -> " + formatDate(getNgayKetThuc())
                + " | Tong chi phi: " + String.format("%,.0f", tinhTongChiPhi()) + " VND";
    }
}