package th3;

public class DuAnXayDung extends DuAn {
    private static final long serialVersionUID = 1L;

    private String diaDiemThiCong;
    private double dienTichM2;
    private double phiVatLieu;

    public DuAnXayDung() {
    }

    public DuAnXayDung(
        String maDuAn,
        String tenDuAn,
        double kinhPhi,
        String ngayBatDau,
        String ngayKetThuc,
        String diaDiemThiCong,
        double dienTichM2,
        double phiVatLieu
    ) throws Exception {
        super(maDuAn, tenDuAn, kinhPhi, ngayBatDau, ngayKetThuc);
        setDiaDiemThiCong(diaDiemThiCong);
        setDienTichM2(dienTichM2);
        setPhiVatLieu(phiVatLieu);
    }

    public String getDiaDiemThiCong() {
        return diaDiemThiCong;
    }

    public void setDiaDiemThiCong(String diaDiemThiCong) throws Exception {
        if (diaDiemThiCong == null || diaDiemThiCong.trim().isEmpty()) {
            throw new Exception("Dia diem thi cong khong duoc de trong.");
        }
        this.diaDiemThiCong = diaDiemThiCong.trim();
    }

    public double getDienTichM2() {
        return dienTichM2;
    }

    public void setDienTichM2(double dienTichM2) throws Exception {
        if (dienTichM2 <= 0) {
            throw new Exception("Dien tich phai > 0.");
        }
        this.dienTichM2 = dienTichM2;
    }

    public double getPhiVatLieu() {
        return phiVatLieu;
    }

    public void setPhiVatLieu(double phiVatLieu) throws Exception {
        if (phiVatLieu < 0) {
            throw new Exception("Phi vat lieu phai >= 0.");
        }
        this.phiVatLieu = phiVatLieu;
    }

    @Override
    public double tinhTongChiPhi() {
        // Ví dụ công thức: kinh phí gốc + phí vật liệu + chi phí theo diện tích
        return kinhPhi + phiVatLieu + (dienTichM2 * 200.0);
    }

    @Override
    public String toDataString() {
        return String.join("|",
            "XD",
            maDuAn,
            tenDuAn,
            String.valueOf(kinhPhi),
            ngayBatDau,
            ngayKetThuc,
            diaDiemThiCong,
            String.valueOf(dienTichM2),
            String.valueOf(phiVatLieu)
        );
    }

    @Override
    public String toString() {
        return "[Xay Dung] " + super.toString()
            + String.format(" | Dia diem: %s | Dien tich: %.2f m2 | Vat lieu: %.2f", diaDiemThiCong, dienTichM2, phiVatLieu);
    }
}