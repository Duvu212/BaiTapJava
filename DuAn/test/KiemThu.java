import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import th3.*;

public class KiemThu {
    private static int count;
    interface Case { void run() throws IOException; }

    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("Sai ở phép kiểm tra " + (count + 1));
        count++;
    }

    private static void reject(Case action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IOException expected) {
            count++;
            return;
        }
        throw new AssertionError("Cần từ chối ở phép kiểm tra " + (count + 1));
    }

    public static void main(String[] args) throws IOException {
        LocalDate day = LocalDate.of(2024, 2, 29);
        var a = new duan.DuAnPhanMem("A", "Mẫu", 100, day, day, "Java", 2, 10);
        var b = new duan.DuAnXayDung("B", "Mẫu", 100, day, day, "Huế", 2, 10);
        check(a.tinhTongChiPhi() == 110);
        check(b.tinhTongChiPhi() == 110);
        reject(() -> a.setMaDuAn(" "));
        reject(() -> a.setTenDuAn(null));
        reject(() -> a.setCongNgheChinh(null));
        reject(() -> a.setSoLuongDev(-1));
        reject(() -> a.setChiPhiLicense(-1));
        reject(() -> a.setKinhPhi(Double.NaN));
        reject(() -> b.setDiaDiemThiCong(""));
        reject(() -> b.setDienTichM2(0));
        reject(() -> b.setPhiVatLieu(-1));
        reject(() -> b.setNgayBatDau(day.plusDays(1)));

        var c = new TH2.DuAnPhanMem("C", "Mẫu", 100, day, day, "Java", 2, 10);
        var d = new TH2.DuAnXayDung("D", "Mẫu", 100, day, day, "Huế", 2, 10);
        check(c.kiemTraHopLe() && d.kiemTraHopLe());
        check(c.tinhTongChiPhi() == 110);
        check(d.tinhTongChiPhi() == 110);
        reject(() -> c.setNgayBatDau(null));
        reject(() -> d.setNgayKetThuc(day.minusDays(1)));
        reject(() -> c.setKinhPhi(Double.POSITIVE_INFINITY));
        reject(() -> d.setDienTichM2(Double.NaN));
        reject(() -> c.setChiPhiLicense(-1));
        reject(() -> c.setSoLuongDev(-1));
        reject(() -> d.setPhiVatLieu(-1));

        var pm = new DuAnPhanMem("PM", "Mẫu", 100, "29/02/2024", "01/03/2024", "Java", 2, 10);
        var xd = new DuAnXayDung("XD", "Mẫu", 100, "29/02/2024", "01/03/2024", "Huế", 2, 10);
        check(pm.tinhTongChiPhi() == 10110);
        check(xd.tinhTongChiPhi() == 510);
        reject(() -> pm.setNgayKetThuc("31/02/2026"));
        reject(() -> pm.setNgayBatDau("02/03/2024"));
        reject(() -> pm.setNgayKetThuc("28/02/2024"));
        reject(() -> pm.setNgayKetThuc("29/02/2025"));
        reject(() -> pm.setNgayKetThuc("abc"));
        reject(() -> pm.setTenDuAn("A|B"));
        reject(() -> pm.setKinhPhi(Double.NaN));
        reject(() -> pm.setSoLuongDev(-1));
        reject(() -> xd.setDienTichM2(0));
        reject(() -> xd.setPhiVatLieu(Double.NEGATIVE_INFINITY));
        var m = new Management(new Scanner(""));
        var list = new ArrayList<DuAn>();
        m.add(list, pm);
        m.add(list, xd);
        reject(() -> m.add(list, pm));
        reject(() -> m.remove(list, ""));
        check(!m.remove(list, "khác"));
        Path file = Files.createTempFile("test", ".tmp");
        String name = file.toString();
        try {
            for (boolean txt : new boolean[]{true, false}) {
                m.save(list, name, txt);
                list.clear();
                m.load(list, name, txt);
                check(list.size() == 2);
                check(list.get(0).toDataString().equals(pm.toDataString()));
                check(list.get(1).toDataString().equals(xd.toDataString()));
                var dup = new ArrayList<>(list);
                dup.add(pm);
                m.save(dup, name, txt);
                reject(() -> m.load(list, name, txt));
                check(list.size() == 2);
                Files.writeString(file, "PM|1|2");
                reject(() -> m.load(list, name, txt));
                check(list.size() == 2);
            }
        } finally {
            Files.deleteIfExists(file);
        }
        check(m.remove(list, " pm "));
        check(list.size() == 1);
        System.out.println("Đạt " + count + " phép kiểm tra.");
    }
}
