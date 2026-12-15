package th3;

import static common.Format.*;

public class DuAnPhanMem extends DuAn {
    private static final long serialVersionUID = 1L;

    private String congNgheChinh;
    private int soLuongDev;
    private double chiPhiLicense;

    public DuAnPhanMem(
        String maDuAn,
        String tenDuAn,
        double kinhPhi,
        String ngayBatDau,
        String ngayKetThuc,
        String congNgheChinh,
        int soLuongDev,
        double chiPhiLicense
    ) {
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
            throw new IllegalArgumentException("Số lập trình viên phải >= 0.");
        }
        this.soLuongDev = soLuongDev;
    }

    public double getChiPhiLicense() {
        return chiPhiLicense;
    }

    public final void setChiPhiLicense(double chiPhiLicense) {
        if (!Double.isFinite(chiPhiLicense) || chiPhiLicense < 0) {
            throw new IllegalArgumentException("Phí bản quyền phải >= 0.");
        }
        this.chiPhiLicense = chiPhiLicense;
    }

    @Override
    public double tinhTongChiPhi() {
        // Ví dụ công thức: kinh phí gốc + chi phí license + phụ phí nhân sự
        return getKinhPhi() + chiPhiLicense + (soLuongDev * 5000.0);
    }

    @Override
    public String toDataString() {
        return String.join("|",
            "PM",
            getMaDuAn(),
            getTenDuAn(),
            String.valueOf(getKinhPhi()),
            getNgayBatDau(),
            getNgayKetThuc(),
            congNgheChinh,
            String.valueOf(soLuongDev),
            String.valueOf(chiPhiLicense)
        );
    }

    @Override
    public String toString() {
        return "[PHẦN MỀM] " + super.toString()
                + "\n  Công nghệ       " + congNgheChinh + " | " + number(soLuongDev) + " lập trình viên"
                + "\n  Phí bản quyền   " + money(chiPhiLicense)
                + "\n  Nhân công       " + number(soLuongDev) + " × " + money(5000) + " = " + money(soLuongDev * 5000.0)
                + "\n  TỔNG CHI PHÍ    " + money(tinhTongChiPhi());
    }
}
