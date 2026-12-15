package th3;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import static common.Format.*;

public class Management implements IManagement {
    private final Scanner sc;

    public Management(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {
        System.out.println("""

                TH3 | QUẢN LÝ DỰ ÁN
                1. Thêm dự án             2. Xem danh sách và tổng chi phí
                3. Xóa theo mã            8. Thêm hai dự án mẫu
                4. Lưu vào duan.txt       5. Đọc duan.txt
                6. Lưu vào duan.dat       7. Đọc duan.dat
                0. Kết thúc phần TH3
                """);
    }

    String ask(String prompt) {
        System.out.print(prompt + ": ");
        return sc.nextLine().strip();
    }

    private double amount(String prompt) {
        String raw = ask(prompt).replace(',', '.');
        if (!raw.matches("-?[0-9]+([.][0-9]+)?")) throw new NumberFormatException();
        return Double.parseDouble(raw);
    }

    public void input(ArrayList<DuAn> list) {
        int n = Integer.parseInt(ask("Số dự án cần thêm"));
        if (n <= 0) throw new IllegalArgumentException("Số dự án phải lớn hơn 0.");
        System.out.println("Ngày theo dd/MM/yyyy. Nhập tiền bằng đồng, không tách hàng nghìn.");
        for (int i = 1; i <= n; i++) {
            System.out.println("Dự án " + i + "/" + n);
            try {
                int type = Integer.parseInt(ask("Loại (1 phần mềm, 2 xây dựng)"));
                if (type != 1 && type != 2) throw new IllegalArgumentException("Chỉ chọn 1 hoặc 2.");
                String id = text(ask("Mã dự án"), "Mã");
                checkId(list, id);
                String name = ask("Tên dự án");
                double budget = amount("Kinh phí gốc");
                String start = ask("Ngày bắt đầu");
                String end = ask("Ngày kết thúc");
                DuAn item = type == 1
                        ? new DuAnPhanMem(id, name, budget, start, end, ask("Công nghệ"),
                            Integer.parseInt(ask("Số lập trình viên")), amount("Phí bản quyền"))
                        : new DuAnXayDung(id, name, budget, start, end, ask("Địa điểm"),
                            amount("Diện tích (m²)"), amount("Phí vật liệu"));
                add(list, item);
                System.out.println("Đã thêm " + id + ". Tổng chi phí " + money(item.tinhTongChiPhi()));
            } catch (IllegalArgumentException ex) {
                System.out.println(ex instanceof NumberFormatException ? "Sai định dạng số." : ex.getMessage());
                if (!ask("Nhập lại dự án này? (c/k)").equalsIgnoreCase("c")) return;
                i--;
            }
        }
    }

    private void checkId(ArrayList<DuAn> list, String id) {
        for (DuAn item : list)
            if (item.getMaDuAn().equalsIgnoreCase(id))
                throw new IllegalArgumentException("Mã " + id + " đã tồn tại.");
    }

    public void add(ArrayList<DuAn> list, DuAn item) {
        if (list == null || item == null) throw new IllegalArgumentException("Thiếu danh sách hoặc dự án.");
        checkId(list, item.getMaDuAn());
        if (!Double.isFinite(item.tinhTongChiPhi())) throw new IllegalArgumentException("Tổng chi phí quá lớn.");
        list.add(item);
    }

    public boolean remove(ArrayList<DuAn> list, String id) {
        String code = text(id, "Mã cần xóa");
        return list.removeIf(item -> item.getMaDuAn().equalsIgnoreCase(code));
    }

    public void print(ArrayList<DuAn> list) {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống. Chọn 1 để nhập hoặc 8 để xem ví dụ.");
            return;
        }
        double total = 0;
        for (DuAn item : list) {
            System.out.println();
            System.out.println(item);
            total += item.tinhTongChiPhi();
        }
        System.out.println("------------------------------------------------------");
        System.out.println("TỔNG CỘNG (" + list.size() + " dự án)    " + money(total));
    }

    void sample(ArrayList<DuAn> list) {
        var temp = new ArrayList<>(list);
        add(temp, new DuAnPhanMem("PM01", "Hệ thống quản lý bệnh viện", 120000000,
                "01/03/2026", "30/10/2026", "Java Spring Boot & React", 5, 25000000));
        add(temp, new DuAnXayDung("XD01", "Khu nhà ở xã hội Hà Nội", 500000000,
                "15/04/2026", "20/12/2026", "Đông Anh, Hà Nội", 1500, 180000000));
        list.clear();
        list.addAll(temp);
        print(list);
    }

    public void save(ArrayList<DuAn> list, String fileName, boolean isText) throws IOException {
        Path file = Path.of(fileName).toAbsolutePath();
        Path temp = Files.createTempFile(file.getParent(), "duan", ".tmp");
        try {
            if (isText) {
                try (var out = Files.newBufferedWriter(temp)) {
                    for (DuAn item : list) {
                        out.write(item.toDataString());
                        out.newLine();
                    }
                }
            } else {
                try (var out = new ObjectOutputStream(Files.newOutputStream(temp))) {
                    out.writeObject(list);
                }
            }
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private DuAn parse(String line) {
        String[] f = line.split("\\|", -1);
        if (f.length != 9) throw new IllegalArgumentException("Cần đủ 9 trường dữ liệu.");
        double budget = Double.parseDouble(f[3]);
        double fee = Double.parseDouble(f[8]);
        return switch (f[0]) {
            case "PM" -> new DuAnPhanMem(f[1], f[2], budget, f[4], f[5], f[6], Integer.parseInt(f[7]), fee);
            case "XD" -> new DuAnXayDung(f[1], f[2], budget, f[4], f[5], f[6], Double.parseDouble(f[7]), fee);
            default -> throw new IllegalArgumentException("Loại dự án phải là PM hoặc XD.");
        };
    }

    public void load(ArrayList<DuAn> list, String fileName, boolean isText) throws IOException {
        Path file = Path.of(fileName);
        ArrayList<DuAn> temp = new ArrayList<>();
        if (isText) {
            try (var in = Files.newBufferedReader(file)) {
                int row = 0;
                String line;
                while ((line = in.readLine()) != null) {
                    row++;
                    if (line.isBlank()) continue;
                    try {
                        add(temp, parse(line));
                    } catch (IllegalArgumentException e) {
                        throw new IOException("Dòng " + row + " không hợp lệ. " +
                                (e instanceof NumberFormatException ? "Sai định dạng số." : e.getMessage()));
                    }
                }
            }
        } else {
            try (var in = new ObjectInputStream(Files.newInputStream(file))) {
                in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                        "maxdepth=10;maxarray=100000;java.util.ArrayList;java.lang.Object;th3.DuAn;th3.DuAnPhanMem;th3.DuAnXayDung;!*"));
                if (!(in.readObject() instanceof ArrayList<?> data)) throw new IOException("Sai kiểu danh sách.");
                for (Object obj : data) {
                    if (!(obj instanceof DuAn item)) throw new IOException("Sai kiểu dự án.");
                    add(temp, parse(item.toDataString()));
                }
            } catch (ClassNotFoundException | ObjectStreamException | EOFException e) {
                throw new IOException("Tệp nhị phân không hợp lệ.");
            }
        }
        // Chỉ thay danh sách hiện tại khi toàn bộ dữ liệu đã hợp lệ.
        list.clear();
        list.addAll(temp);
    }
}
