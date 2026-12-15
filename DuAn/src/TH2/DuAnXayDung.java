package TH2;

import static common.Format.*;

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

    public final void setDiaDiemThiCong(String diaDiemThiCong) {
        this.diaDiemThiCong = text(diaDiemThiCong, "Địa điểm");
    }

    public double getDienTichM2() {
        return dienTichM2;
    }

    public final void setDienTichM2(double dienTichM2) {
        if (!Double.isFinite(dienTichM2) || dienTichM2 <= 0) {
            throw new IllegalArgumentException("Diện tích phải lớn hơn 0!");
        }
        this.dienTichM2 = dienTichM2;
    }

    public double getPhiVatLieu() {
        return phiVatLieu;
    }

    public final void setPhiVatLieu(double phiVatLieu) {
        if (!Double.isFinite(phiVatLieu) || phiVatLieu < 0) {
            throw new IllegalArgumentException("Phí vật liệu không được âm!");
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
    public String toString() {
        return "[XÂY DỰNG] " + super.toString()
                + "\n  Địa điểm        " + diaDiemThiCong + " | " + number(dienTichM2) + " m²"
                + "\n  Phí vật liệu    " + money(phiVatLieu)
                + "\n  TỔNG CHI PHÍ    " + money(tinhTongChiPhi());
    }
}
