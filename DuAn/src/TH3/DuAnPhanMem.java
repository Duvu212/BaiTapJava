package th3;

public class DuAnPhanMem extends DuAn {
    private static final long serialVersionUID = 1L;

    private String congNgheChinh;
    private int soLuongDev;
    private double chiPhiLicense;

    public DuAnPhanMem() {
    }

    public DuAnPhanMem(
        String maDuAn,
        String tenDuAn,
        double kinhPhi,
        String ngayBatDau,
        String ngayKetThuc,
        String congNgheChinh,
        int soLuongDev,
        double chiPhiLicense
    ) throws Exception {
        super(maDuAn, tenDuAn, kinhPhi, ngayBatDau, ngayKetThuc);
        setCongNgheChinh(congNgheChinh);
        setSoLuongDev(soLuongDev);
        setChiPhiLicense(chiPhiLicense);
    }

    public String getCongNgheChinh() {
        return congNgheChinh;
    }

    public void setCongNgheChinh(String congNgheChinh) throws Exception {
        if (congNgheChinh == null || congNgheChinh.trim().isEmpty()) {
            throw new Exception("Cong nghe chinh khong duoc de trong.");
        }
        this.congNgheChinh = congNgheChinh.trim();
    }

    public int getSoLuongDev() {
        return soLuongDev;
    }

    public void setSoLuongDev(int soLuongDev) throws Exception {
        if (soLuongDev < 0) {
            throw new Exception("So luong dev phai >= 0.");
        }
        this.soLuongDev = soLuongDev;
    }

    public double getChiPhiLicense() {
        return chiPhiLicense;
    }

    public void setChiPhiLicense(double chiPhiLicense) throws Exception {
        if (chiPhiLicense < 0) {
            throw new Exception("Chi phi license phai >= 0.");
        }
        this.chiPhiLicense = chiPhiLicense;
    }

    @Override
    public double tinhTongChiPhi() {
        // Ví dụ công thức: kinh phí gốc + chi phí license + phụ phí nhân sự
        return kinhPhi + chiPhiLicense + (soLuongDev * 5000.0);
    }

    @Override
    public String toDataString() {
        return String.join("|",
            "PM",
            maDuAn,
            tenDuAn,
            String.valueOf(kinhPhi),
            ngayBatDau,
            ngayKetThuc,
            congNgheChinh,
            String.valueOf(soLuongDev),
            String.valueOf(chiPhiLicense)
        );
    }

    @Override
    public String toString() {
        return "[Phan Mem] " + super.toString()
            + String.format(" | Cong nghe: %s | Dev: %d | License: %.2f", congNgheChinh, soLuongDev, chiPhiLicense);
    }
}