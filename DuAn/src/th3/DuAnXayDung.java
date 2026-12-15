package th3;

import static common.Format.*;

public class DuAnXayDung extends DuAn {
    private static final long serialVersionUID = 1L;

    private String diaDiemThiCong;
    private double dienTichM2;
    private double phiVatLieu;

    public DuAnXayDung(
        String maDuAn,
        String tenDuAn,
        double kinhPhi,
        String ngayBatDau,
        String ngayKetThuc,
        String diaDiemThiCong,
        double dienTichM2,
        double phiVatLieu
    ) {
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
            throw new IllegalArgumentException("Diện tích phải > 0.");
        }
        this.dienTichM2 = dienTichM2;
    }

    public double getPhiVatLieu() {
        return phiVatLieu;
    }

    public final void setPhiVatLieu(double phiVatLieu) {
        if (!Double.isFinite(phiVatLieu) || phiVatLieu < 0) {
            throw new IllegalArgumentException("Phí vật liệu phải >= 0.");
        }
        this.phiVatLieu = phiVatLieu;
    }

    @Override
    public double tinhTongChiPhi() {
        // Ví dụ công thức: kinh phí gốc + phí vật liệu + chi phí theo diện tích
        return getKinhPhi() + phiVatLieu + (dienTichM2 * 200.0);
    }

    @Override
    public String toDataString() {
        return String.join("|",
            "XD",
            getMaDuAn(),
            getTenDuAn(),
            String.valueOf(getKinhPhi()),
            getNgayBatDau(),
            getNgayKetThuc(),
            diaDiemThiCong,
            String.valueOf(dienTichM2),
            String.valueOf(phiVatLieu)
        );
    }

    @Override
    public String toString() {
        return "[XÂY DỰNG] " + super.toString()
                + "\n  Địa điểm        " + diaDiemThiCong + " | " + number(dienTichM2) + " m²"
                + "\n  Phí vật liệu    " + money(phiVatLieu)
                + "\n  Theo diện tích  " + number(dienTichM2) + " × " + money(200) + " = " + money(dienTichM2 * 200)
                + "\n  TỔNG CHI PHÍ    " + money(tinhTongChiPhi());
    }
}
