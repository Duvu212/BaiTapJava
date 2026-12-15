package TH4;

import java.awt.CardLayout;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 * Giao diện Quản lý dự án (TH4 - Java Swing)
 * Đã kết nối hoàn chỉnh với IManagement & Management trong package TH4.
 */
public class QuanLyDuAnFrame extends javax.swing.JFrame {

    private final IManagement management = new Management();
    private final ArrayList<DuAn> danhSach = new ArrayList<>();

    public QuanLyDuAnFrame() {
        initComponents();
        setLocationRelativeTo(null);
        khoiTaoDuLieuMau();
        hienThiBang(danhSach);
    }

    private void khoiTaoDuLieuMau() {
        try {
            management.add(danhSach, new DuAnPhanMem(
                    "PM01", "QL Bệnh viện", 120000000,
                    "01/03/2026", "30/10/2026",
                    "Java Spring", 5, 25000000));
            management.add(danhSach, new DuAnXayDung(
                    "XD01", "Nhà ở Xã hội", 500000000,
                    "15/04/2026", "20/12/2026",
                    "Đông Anh, Hà Nội", 1500, 180000000));
        } catch (Exception ex) {
            // Dự phòng nếu lớp DuAn yêu cầu định dạng ngày yyyy-MM-dd
            try {
                danhSach.clear();
                management.add(danhSach, new DuAnPhanMem(
                        "PM01", "QL Bệnh viện", 120000000,
                        "2026-03-01", "2026-10-30",
                        "Java Spring", 5, 25000000));
                management.add(danhSach, new DuAnXayDung(
                        "XD01", "Nhà ở Xã hội", 500000000,
                        "2026-04-15", "2026-12-20",
                        "Đông Anh, Hà Nội", 1500, 180000000));
            } catch (Exception ignore) {
                danhSach.clear();
            }
        }
    }

    private DuAn taoDuAnTuForm() throws Exception {
        String ma = txtMaDuAn.getText().trim();
        String ten = txtTenDuAn.getText().trim();
        String ngayBD = txtNgayBatDau.getText().trim();
        String ngayKT = txtNgayKetThuc.getText().trim();

        double kinhPhi;
        try {
            kinhPhi = Double.parseDouble(txtKinhPhi.getText().trim());
        } catch (NumberFormatException ex) {
            throw new Exception("Kinh phí phải là số hợp lệ!");
        }

        if (cboLoaiDuAn.getSelectedIndex() == 0) {
            String congNghe = txtCongNghe.getText().trim();
            int soDev;
            double license;
            try {
                soDev = Integer.parseInt(txtSoLuongDev.getText().trim());
            } catch (NumberFormatException ex) {
                throw new Exception("Số lượng Dev phải là số nguyên hợp lệ!");
            }
            try {
                license = Double.parseDouble(txtChiPhiLicense.getText().trim());
            } catch (NumberFormatException ex) {
                throw new Exception("Chi phí License phải là số hợp lệ!");
            }
            return new DuAnPhanMem(ma, ten, kinhPhi, ngayBD, ngayKT, congNghe, soDev, license);
        } else {
            String diaDiem = txtDiaDiem.getText().trim();
            double dienTich;
            double phiVatLieu;
            try {
                dienTich = Double.parseDouble(txtDienTich.getText().trim());
            } catch (NumberFormatException ex) {
                throw new Exception("Diện tích (m2) phải là số hợp lệ!");
            }
            try {
                phiVatLieu = Double.parseDouble(txtPhiVatLieu.getText().trim());
            } catch (NumberFormatException ex) {
                throw new Exception("Phí vật liệu phải là số hợp lệ!");
            }
            return new DuAnXayDung(ma, ten, kinhPhi, ngayBD, ngayKT, diaDiem, dienTich, phiVatLieu);
        }
    }

    private void hienThiBang(ArrayList<DuAn> ds) {
        DefaultTableModel model = (DefaultTableModel) tblDuAn.getModel();
        model.setRowCount(0);
        for (DuAn da : ds) {
            String loai = (da instanceof DuAnPhanMem) ? "Phần mềm" : "Xây dựng";
            model.addRow(new Object[]{
                da.getMaDuAn(),
                da.getTenDuAn(),
                loai,
                String.format("%,.0f", da.getKinhPhi()),
                String.valueOf(da.getNgayBatDau()),
                String.valueOf(da.getNgayKetThuc()),
                String.format("%,.0f", da.tinhTongChiPhi())
            });
        }
        capNhatThongKe(ds);
    }

    private void capNhatThongKe(ArrayList<DuAn> ds) {
        double tongChiPhi = 0;
        for (DuAn da : ds) {
            tongChiPhi += da.tinhTongChiPhi();
        }
        lblTongSoDuAn.setText("Tổng số dự án: " + ds.size());
        lblTongChiPhi.setText(String.format("Tổng chi phí toàn bộ: %,.0f VND", tongChiPhi));
    }

    private DuAn timTheoMa(String ma) {
        for (DuAn da : danhSach) {
            if (da.getMaDuAn().equalsIgnoreCase(ma)) {
                return da;
            }
        }
        return null;
    }

    private int timViTriTheoMa(String ma) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaDuAn().equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    private void lamMoiForm() {
        txtMaDuAn.setText("");
        txtTenDuAn.setText("");
        txtKinhPhi.setText("");
        txtNgayBatDau.setText("");
        txtNgayKetThuc.setText("");
        txtCongNghe.setText("");
        txtSoLuongDev.setText("");
        txtChiPhiLicense.setText("");
        txtDiaDiem.setText("");
        txtDienTich.setText("");
        txtPhiVatLieu.setText("");
        txtMaDuAn.setEditable(true);
        cboLoaiDuAn.setEnabled(true);
        tblDuAn.clearSelection();
    }

    private void luuFile(boolean isText) {
        JFileChooser chooser = new JFileChooser();
        String ext = isText ? "txt" : "dat";
        chooser.setDialogTitle(isText ? "Lưu danh sách ra file văn bản (.txt)" : "Lưu danh sách ra file nhị phân (.dat)");
        chooser.setFileFilter(new FileNameExtensionFilter(isText ? "Text files (*.txt)" : "Binary files (*.dat)", ext));
        chooser.setSelectedFile(new File("duan." + ext));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            if (!path.toLowerCase().endsWith("." + ext)) {
                path += "." + ext;
            }
            try {
                management.save(danhSach, path, isText);
                JOptionPane.showMessageDialog(this, "Đã lưu file thành công:" + path,
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi lưu file: " + ex.getMessage(),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void docFile(boolean isText) {
        JFileChooser chooser = new JFileChooser();
        String ext = isText ? "txt" : "dat";
        chooser.setDialogTitle(isText ? "Đọc danh sách từ file văn bản (.txt)" : "Đọc danh sách từ file nhị phân (.dat)");
        chooser.setFileFilter(new FileNameExtensionFilter(isText ? "Text files (*.txt)" : "Binary files (*.dat)", ext));

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            try {
                management.load(danhSach, path, isText);
                hienThiBang(danhSach);
                lamMoiForm();
                JOptionPane.showMessageDialog(this, "Đã đọc " + danhSach.size() + " dự án từ file thành công!",
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi đọc file: " + ex.getMessage(),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlMain = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        pnlThongTin = new javax.swing.JPanel();
        pnlLoaiDuAn = new javax.swing.JPanel();
        lblLoaiDuAn = new javax.swing.JLabel();
        cboLoaiDuAn = new javax.swing.JComboBox<>();
        pnlFields = new javax.swing.JPanel();
        pnlThongTinChung = new javax.swing.JPanel();
        lblMaDuAn = new javax.swing.JLabel();
        txtMaDuAn = new javax.swing.JTextField();
        lblTenDuAn = new javax.swing.JLabel();
        txtTenDuAn = new javax.swing.JTextField();
        lblKinhPhi = new javax.swing.JLabel();
        txtKinhPhi = new javax.swing.JTextField();
        lblNgayBatDau = new javax.swing.JLabel();
        txtNgayBatDau = new javax.swing.JTextField();
        lblNgayKetThuc = new javax.swing.JLabel();
        txtNgayKetThuc = new javax.swing.JTextField();
        pnlRiengWrapper = new javax.swing.JPanel();
        pnlRieng = new javax.swing.JPanel();
        pnlPhanMem = new javax.swing.JPanel();
        lblCongNghe = new javax.swing.JLabel();
        txtCongNghe = new javax.swing.JTextField();
        lblSoLuongDev = new javax.swing.JLabel();
        txtSoLuongDev = new javax.swing.JTextField();
        lblChiPhiLicense = new javax.swing.JLabel();
        txtChiPhiLicense = new javax.swing.JTextField();
        lblGhiChuPM = new javax.swing.JLabel();
        pnlXayDung = new javax.swing.JPanel();
        lblDiaDiem = new javax.swing.JLabel();
        txtDiaDiem = new javax.swing.JTextField();
        lblDienTich = new javax.swing.JLabel();
        txtDienTich = new javax.swing.JTextField();
        lblPhiVatLieu = new javax.swing.JLabel();
        txtPhiVatLieu = new javax.swing.JTextField();
        lblGhiChuXD = new javax.swing.JLabel();
        pnlChucNang = new javax.swing.JPanel();
        pnlButtons = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlTimKiem = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnHienTatCa = new javax.swing.JButton();
        pnlDanhSach = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDuAn = new javax.swing.JTable();
        pnlThongKe = new javax.swing.JPanel();
        lblTongSoDuAn = new javax.swing.JLabel();
        lblTongChiPhi = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        mnuFile = new javax.swing.JMenu();
        mniLuuTxt = new javax.swing.JMenuItem();
        mniDocTxt = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniLuuDat = new javax.swing.JMenuItem();
        mniDocDat = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý dự án - [Hệ thống quản lý dự án Java Swing]");
        setPreferredSize(new java.awt.Dimension(960, 700));

        pnlMain.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 14, 12, 14));
        pnlMain.setLayout(new java.awt.BorderLayout(0, 10));

        pnlTop.setLayout(new java.awt.BorderLayout(0, 8));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(43, 112, 192));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("QUẢN LÝ DỰ ÁN");
        pnlTop.add(lblTitle, java.awt.BorderLayout.NORTH);

        pnlThongTin.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin dự án", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13))); // NOI18N
        pnlThongTin.setLayout(new java.awt.BorderLayout(0, 8));

        pnlLoaiDuAn.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblLoaiDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLoaiDuAn.setText("Loại dự án:");
        pnlLoaiDuAn.add(lblLoaiDuAn);

        cboLoaiDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLoaiDuAn.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dự án Phần mềm", "Dự án Xây dựng" }));
        cboLoaiDuAn.setPreferredSize(new java.awt.Dimension(190, 28));
        cboLoaiDuAn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLoaiDuAnActionPerformed(evt);
            }
        });
        pnlLoaiDuAn.add(cboLoaiDuAn);

        pnlThongTin.add(pnlLoaiDuAn, java.awt.BorderLayout.NORTH);

        pnlFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 8, 6, 8));
        pnlFields.setLayout(new java.awt.GridLayout(1, 2, 14, 0));

        pnlThongTinChung.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin chung", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13))); // NOI18N
        pnlThongTinChung.setLayout(new java.awt.GridBagLayout());

        lblMaDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaDuAn.setText("Mã dự án:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlThongTinChung.add(lblMaDuAn, gridBagConstraints);

        txtMaDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlThongTinChung.add(txtMaDuAn, gridBagConstraints);

        lblTenDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTenDuAn.setText("Tên dự án:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlThongTinChung.add(lblTenDuAn, gridBagConstraints);

        txtTenDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlThongTinChung.add(txtTenDuAn, gridBagConstraints);

        lblKinhPhi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKinhPhi.setText("Kinh phí:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlThongTinChung.add(lblKinhPhi, gridBagConstraints);

        txtKinhPhi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlThongTinChung.add(txtKinhPhi, gridBagConstraints);

        lblNgayBatDau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayBatDau.setText("Ngày bắt đầu:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlThongTinChung.add(lblNgayBatDau, gridBagConstraints);

        txtNgayBatDau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlThongTinChung.add(txtNgayBatDau, gridBagConstraints);

        lblNgayKetThuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayKetThuc.setText("Ngày kết thúc:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 8, 8);
        pnlThongTinChung.add(lblNgayKetThuc, gridBagConstraints);

        txtNgayKetThuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 8, 8);
        pnlThongTinChung.add(txtNgayKetThuc, gridBagConstraints);

        pnlFields.add(pnlThongTinChung);

        pnlRiengWrapper.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin riêng (Dự án Phần mềm)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13))); // NOI18N
        pnlRiengWrapper.setLayout(new java.awt.BorderLayout());

        pnlRieng.setLayout(new java.awt.CardLayout());

        pnlPhanMem.setLayout(new java.awt.GridBagLayout());

        lblCongNghe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCongNghe.setText("Công nghệ chính:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlPhanMem.add(lblCongNghe, gridBagConstraints);

        txtCongNghe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlPhanMem.add(txtCongNghe, gridBagConstraints);

        lblSoLuongDev.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoLuongDev.setText("Số lượng Dev:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlPhanMem.add(lblSoLuongDev, gridBagConstraints);

        txtSoLuongDev.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlPhanMem.add(txtSoLuongDev, gridBagConstraints);

        lblChiPhiLicense.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChiPhiLicense.setText("Chi phí License:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlPhanMem.add(lblChiPhiLicense, gridBagConstraints);

        txtChiPhiLicense.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlPhanMem.add(txtChiPhiLicense, gridBagConstraints);

        lblGhiChuPM.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblGhiChuPM.setForeground(new java.awt.Color(128, 128, 128));
        lblGhiChuPM.setText("(Khi chọn Xây dựng: Địa điểm thi công | Diện tích (m2) | Phí vật liệu)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 8, 8, 8);
        pnlPhanMem.add(lblGhiChuPM, gridBagConstraints);

        pnlRieng.add(pnlPhanMem, "PM");

        pnlXayDung.setLayout(new java.awt.GridBagLayout());

        lblDiaDiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDiaDiem.setText("Địa điểm thi công:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlXayDung.add(lblDiaDiem, gridBagConstraints);

        txtDiaDiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlXayDung.add(txtDiaDiem, gridBagConstraints);

        lblDienTich.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDienTich.setText("Diện tích (m2):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlXayDung.add(lblDienTich, gridBagConstraints);

        txtDienTich.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlXayDung.add(txtDienTich, gridBagConstraints);

        lblPhiVatLieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPhiVatLieu.setText("Phí vật liệu:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 8);
        pnlXayDung.add(lblPhiVatLieu, gridBagConstraints);

        txtPhiVatLieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 4, 5, 8);
        pnlXayDung.add(txtPhiVatLieu, gridBagConstraints);

        lblGhiChuXD.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblGhiChuXD.setForeground(new java.awt.Color(128, 128, 128));
        lblGhiChuXD.setText("(Khi chọn Phần mềm: Công nghệ chính | Số lượng Dev | Chi phí License)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 8, 8, 8);
        pnlXayDung.add(lblGhiChuXD, gridBagConstraints);

        pnlRieng.add(pnlXayDung, "XD");

        pnlRiengWrapper.add(pnlRieng, java.awt.BorderLayout.CENTER);

        pnlFields.add(pnlRiengWrapper);

        pnlThongTin.add(pnlFields, java.awt.BorderLayout.CENTER);

        pnlTop.add(pnlThongTin, java.awt.BorderLayout.CENTER);

        pnlChucNang.setLayout(new java.awt.BorderLayout());

        pnlButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 4));

        btnThem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnThem.setText("+ Thêm");
        btnThem.setPreferredSize(new java.awt.Dimension(92, 30));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pnlButtons.add(btnThem);

        btnSua.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnSua.setText("Sửa");
        btnSua.setPreferredSize(new java.awt.Dimension(82, 30));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pnlButtons.add(btnSua);

        btnXoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(82, 30));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pnlButtons.add(btnXoa);

        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(96, 30));
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlButtons.add(btnLamMoi);

        pnlChucNang.add(pnlButtons, java.awt.BorderLayout.WEST);

        pnlTimKiem.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 6, 4));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setText("Tìm mã/tên:");
        pnlTimKiem.add(lblTimKiem);

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setPreferredSize(new java.awt.Dimension(175, 30));
        pnlTimKiem.add(txtTimKiem);

        btnTimKiem.setBackground(new java.awt.Color(59, 130, 196));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setText("Tìm");
        btnTimKiem.setPreferredSize(new java.awt.Dimension(78, 30));
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });
        pnlTimKiem.add(btnTimKiem);

        btnHienTatCa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnHienTatCa.setText("Tất cả");
        btnHienTatCa.setPreferredSize(new java.awt.Dimension(78, 30));
        btnHienTatCa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHienTatCaActionPerformed(evt);
            }
        });
        pnlTimKiem.add(btnHienTatCa);

        pnlChucNang.add(pnlTimKiem, java.awt.BorderLayout.EAST);

        pnlTop.add(pnlChucNang, java.awt.BorderLayout.SOUTH);

        pnlMain.add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlDanhSach.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Danh sách dự án", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13))); // NOI18N
        pnlDanhSach.setLayout(new java.awt.BorderLayout());

        tblDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblDuAn.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã DA", "Tên dự án", "Loại", "Kinh phí", "Bắt đầu", "Kết thúc", "Tổng CP"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDuAn.setRowHeight(26);
        tblDuAn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDuAnMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDuAn);

        pnlDanhSach.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlMain.add(pnlDanhSach, java.awt.BorderLayout.CENTER);

        pnlThongKe.setLayout(new java.awt.BorderLayout());

        lblTongSoDuAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTongSoDuAn.setText("Tổng số dự án: 0");
        pnlThongKe.add(lblTongSoDuAn, java.awt.BorderLayout.WEST);

        lblTongChiPhi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTongChiPhi.setText("Tổng chi phí toàn bộ: 0 VND");
        pnlThongKe.add(lblTongChiPhi, java.awt.BorderLayout.EAST);

        pnlMain.add(pnlThongKe, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlMain, java.awt.BorderLayout.CENTER);

        mnuFile.setText("Tệp");

        mniLuuTxt.setText("Lưu file văn bản (.txt)");
        mniLuuTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLuuTxtActionPerformed(evt);
            }
        });
        mnuFile.add(mniLuuTxt);

        mniDocTxt.setText("Đọc file văn bản (.txt)");
        mniDocTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniDocTxtActionPerformed(evt);
            }
        });
        mnuFile.add(mniDocTxt);
        mnuFile.add(jSeparator1);

        mniLuuDat.setText("Lưu file nhị phân (.dat)");
        mniLuuDat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLuuDatActionPerformed(evt);
            }
        });
        mnuFile.add(mniLuuDat);

        mniDocDat.setText("Đọc file nhị phân (.dat)");
        mniDocDat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniDocDatActionPerformed(evt);
            }
        });
        mnuFile.add(mniDocDat);

        menuBar.add(mnuFile);

        setJMenuBar(menuBar);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboLoaiDuAnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLoaiDuAnActionPerformed
        CardLayout cl = (CardLayout) pnlRieng.getLayout();
        if (cboLoaiDuAn.getSelectedIndex() == 0) {
            cl.show(pnlRieng, "PM");
            pnlRiengWrapper.setBorder(BorderFactory.createTitledBorder("Thông tin riêng (Dự án Phần mềm)"));
        } else {
            cl.show(pnlRieng, "XD");
            pnlRiengWrapper.setBorder(BorderFactory.createTitledBorder("Thông tin riêng (Dự án Xây dựng)"));
        }
    }//GEN-LAST:event_cboLoaiDuAnActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        try {
            DuAn da = taoDuAnTuForm();
            management.add(danhSach, da);
            hienThiBang(danhSach);
            lamMoiForm();
            JOptionPane.showMessageDialog(this, "Thêm dự án thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        String ma = txtMaDuAn.getText().trim();
        int idx = timViTriTheoMa(ma);
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dự án trên bảng để sửa!",
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            DuAn daCapNhat = taoDuAnTuForm();
            danhSach.set(idx, daCapNhat);
            hienThiBang(danhSach);
            lamMoiForm();
            JOptionPane.showMessageDialog(this, "Cập nhật dự án thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi cập nhật", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        int row = tblDuAn.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dự án trên bảng để xóa!",
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String ma = String.valueOf(tblDuAn.getValueAt(row, 0));
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa dự án mã [" + ma + "]?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (management.remove(danhSach, ma)) {
                    hienThiBang(danhSach);
                    lamMoiForm();
                    JOptionPane.showMessageDialog(this, "Đã xóa dự án thành công!",
                            "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Không tìm thấy dự án cần xóa!",
                            "Thông báo", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Lỗi xóa", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        txtTimKiem.setText("");
        lamMoiForm();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        String tuKhoa = txtTimKiem.getText().trim().toLowerCase();
        if (tuKhoa.isEmpty()) {
            hienThiBang(danhSach);
            return;
        }
        ArrayList<DuAn> ketQua = new ArrayList<>();
        for (DuAn da : danhSach) {
            if (da.getMaDuAn().toLowerCase().contains(tuKhoa)
                    || da.getTenDuAn().toLowerCase().contains(tuKhoa)) {
                ketQua.add(da);
            }
        }
        hienThiBang(ketQua);
        if (ketQua.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy dự án nào khớp với: " + txtTimKiem.getText().trim(),
                    "Kết quả tìm kiếm", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnHienTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHienTatCaActionPerformed
        txtTimKiem.setText("");
        hienThiBang(danhSach);
    }//GEN-LAST:event_btnHienTatCaActionPerformed

    private void tblDuAnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDuAnMouseClicked
        int row = tblDuAn.getSelectedRow();
        if (row < 0) {
            return;
        }
        String ma = String.valueOf(tblDuAn.getValueAt(row, 0));
        DuAn da = timTheoMa(ma);
        if (da == null) {
            return;
        }

        txtMaDuAn.setText(da.getMaDuAn());
        txtTenDuAn.setText(da.getTenDuAn());
        txtKinhPhi.setText(String.format("%.0f", da.getKinhPhi()));
        txtNgayBatDau.setText(String.valueOf(da.getNgayBatDau()));
        txtNgayKetThuc.setText(String.valueOf(da.getNgayKetThuc()));

        if (da instanceof DuAnPhanMem) {
            DuAnPhanMem pm = (DuAnPhanMem) da;
            cboLoaiDuAn.setSelectedIndex(0);
            txtCongNghe.setText(pm.getCongNgheChinh());
            txtSoLuongDev.setText(String.valueOf(pm.getSoLuongDev()));
            txtChiPhiLicense.setText(String.format("%.0f", pm.getChiPhiLicense()));
        } else if (da instanceof DuAnXayDung) {
            DuAnXayDung xd = (DuAnXayDung) da;
            cboLoaiDuAn.setSelectedIndex(1);
            txtDiaDiem.setText(xd.getDiaDiemThiCong());
            txtDienTich.setText(String.valueOf(xd.getDienTichM2()));
            txtPhiVatLieu.setText(String.format("%.0f", xd.getPhiVatLieu()));
        }

        txtMaDuAn.setEditable(false);
        cboLoaiDuAn.setEnabled(false);
    }//GEN-LAST:event_tblDuAnMouseClicked

    private void mniLuuTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLuuTxtActionPerformed
        luuFile(true);
    }//GEN-LAST:event_mniLuuTxtActionPerformed

    private void mniDocTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniDocTxtActionPerformed
        docFile(true);
    }//GEN-LAST:event_mniDocTxtActionPerformed

    private void mniLuuDatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLuuDatActionPerformed
        luuFile(false);
    }//GEN-LAST:event_mniLuuDatActionPerformed

    private void mniDocDatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniDocDatActionPerformed
        docFile(false);
    }//GEN-LAST:event_mniDocDatActionPerformed

    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Dùng LookAndFeel mặc định nếu không lấy được giao diện hệ điều hành
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLyDuAnFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHienTatCa;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLoaiDuAn;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblChiPhiLicense;
    private javax.swing.JLabel lblCongNghe;
    private javax.swing.JLabel lblDiaDiem;
    private javax.swing.JLabel lblDienTich;
    private javax.swing.JLabel lblGhiChuPM;
    private javax.swing.JLabel lblGhiChuXD;
    private javax.swing.JLabel lblKinhPhi;
    private javax.swing.JLabel lblLoaiDuAn;
    private javax.swing.JLabel lblMaDuAn;
    private javax.swing.JLabel lblNgayBatDau;
    private javax.swing.JLabel lblNgayKetThuc;
    private javax.swing.JLabel lblPhiVatLieu;
    private javax.swing.JLabel lblSoLuongDev;
    private javax.swing.JLabel lblTenDuAn;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTongChiPhi;
    private javax.swing.JLabel lblTongSoDuAn;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem mniDocDat;
    private javax.swing.JMenuItem mniDocTxt;
    private javax.swing.JMenuItem mniLuuDat;
    private javax.swing.JMenuItem mniLuuTxt;
    private javax.swing.JMenu mnuFile;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlChucNang;
    private javax.swing.JPanel pnlDanhSach;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlLoaiDuAn;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlPhanMem;
    private javax.swing.JPanel pnlRieng;
    private javax.swing.JPanel pnlRiengWrapper;
    private javax.swing.JPanel pnlThongKe;
    private javax.swing.JPanel pnlThongTin;
    private javax.swing.JPanel pnlThongTinChung;
    private javax.swing.JPanel pnlTimKiem;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPanel pnlXayDung;
    private javax.swing.JTable tblDuAn;
    private javax.swing.JTextField txtChiPhiLicense;
    private javax.swing.JTextField txtCongNghe;
    private javax.swing.JTextField txtDiaDiem;
    private javax.swing.JTextField txtDienTich;
    private javax.swing.JTextField txtKinhPhi;
    private javax.swing.JTextField txtMaDuAn;
    private javax.swing.JTextField txtNgayBatDau;
    private javax.swing.JTextField txtNgayKetThuc;
    private javax.swing.JTextField txtPhiVatLieu;
    private javax.swing.JTextField txtSoLuongDev;
    private javax.swing.JTextField txtTenDuAn;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
