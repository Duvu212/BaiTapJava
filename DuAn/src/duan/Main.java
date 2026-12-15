package duan;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DuAn pm = new DuAnPhanMem(
                "PM01",
                "Hệ thống quản lý bệnh viện",
                120000000,
                LocalDate.of(2026, 3, 1),
                LocalDate.of(2026, 10, 30),
                "Java Spring Boot & React",
                5,
                25000000
        );

        DuAn xd = new DuAnXayDung(
                "XD01",
                "Khu nhà ở xã hội Hà Nội",
                500000000,
                LocalDate.of(2026, 4, 15),
                LocalDate.of(2026, 12, 20),
                "Đông Anh, Hà Nội",
                1500.0,
                180000000
        );

        DuAn[] danhSachDuAn = {pm, xd};
        System.out.println("\nTH1 | Kế thừa và đa hình");
        System.out.println("Tổng chi phí = kinh phí gốc + phí bản quyền hoặc phí vật liệu.");
        for (DuAn da : danhSachDuAn) {
            System.out.println();
            System.out.println(da);
        }
    }
}
