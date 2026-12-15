package th3;

import java.io.Serializable;

public abstract class DuAn implements Serializable, IAction {
    private static final long serialVersionUID = 1L;

    protected String maDuAn;
    protected String tenDuAn;
    protected double kinhPhi;
    protected String ngayBatDau;
    protected String ngayKetThuc;

    public DuAn() {
    }

    public DuAn(String maDuAn, String tenDuAn, double kinhPhi, String ngayBatDau, String ngayKetThuc) throws Exception {
        setMaDuAn(maDuAn);
        setTenDuAn(tenDuAn);
        setKinhPhi(kinhPhi);
        setNgayBatDau(ngayBatDau);
        setNgayKetThuc(ngayKetThuc);
    }

    public String getMaDuAn() {
        return maDuAn;
    }

    public void setMaDuAn(String maDuAn) throws Exception {
        if (maDuAn == null || maDuAn.trim().isEmpty()) {
            throw new Exception("Ma du an khong duoc de trong.");
        }
        this.maDuAn = maDuAn.trim();
    }

    public String getTenDuAn() {
        return tenDuAn;
    }

    public void setTenDuAn(String tenDuAn) throws Exception {
        if (tenDuAn == null || tenDuAn.trim().isEmpty()) {
            throw new Exception("Ten du an khong duoc de trong.");
        }
        this.tenDuAn = tenDuAn.trim();
    }

    public double getKinhPhi() {
        return kinhPhi;
    }

    public void setKinhPhi(double kinhPhi) throws Exception {
        if (kinhPhi < 0) {
            throw new Exception("Kinh phi phai >= 0.");
        }
        this.kinhPhi = kinhPhi;
    }

    public String getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(String ngayBatDau) throws Exception {
        if (ngayBatDau == null || ngayBatDau.trim().isEmpty()) {
            throw new Exception("Ngay bat dau khong duoc de trong.");
        }
        this.ngayBatDau = ngayBatDau.trim();
    }

    public String getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(String ngayKetThuc) throws Exception {
        if (ngayKetThuc == null || ngayKetThuc.trim().isEmpty()) {
            throw new Exception("Ngay ket thuc khong duoc de trong.");
        }
        this.ngayKetThuc = ngayKetThuc.trim();
    }

    // Chuyển đổi đối tượng sang 1 dòng dữ liệu văn bản (dùng ký tự '|' làm dấu phân cách)
    public abstract String toDataString();

    public abstract double tinhTongChiPhi();

    @Override
    public void save(String fileName, boolean isText) throws Exception {
        throw new UnsupportedOperationException("Vui long su dung Management.save(list, fileName, isText) cho danh sach.");
    }

    @Override
    public void load(String fileName, boolean isText) throws Exception {
        throw new UnsupportedOperationException("Vui long su dung Management.load(list, fileName, isText) cho danh sach.");
    }

    @Override
    public String toString() {
        return String.format(
            "Ma: %s | Ten: %s | Kinh phi: %.2f | Bat dau: %s | Ket thuc: %s | Tong chi phi: %.2f",
            maDuAn, tenDuAn, kinhPhi, ngayBatDau, ngayKetThuc, tinhTongChiPhi()
        );
    }
}