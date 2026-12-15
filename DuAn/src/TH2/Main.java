package TH2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nTH2 | Interface IAction và kiểm tra dữ liệu");
        try {
            IAction pm = new DuAnPhanMem(
                    "PM01",
                    "Hệ thống quản lý bệnh viện",
                    120000000,
                    LocalDate.of(2026, 3, 1),
                    LocalDate.of(2026, 10, 30),
                    "Java Spring Boot & React",
                    5,
                    25000000
            );

            IAction xd = new DuAnXayDung(
                    "XD01",
                    "Khu nhà ở xã hội Hà Nội",
                    500000000,
                    LocalDate.of(2026, 4, 15),
                    LocalDate.of(2026, 12, 20),
                    "Đông Anh, Hà Nội",
                    1500.0,
                    180000000
            );

            System.out.println("Kiểm tra dữ liệu PM01 và XD01: " +
                    (pm.kiemTraHopLe() && xd.kiemTraHopLe() ? "hợp lệ" : "không hợp lệ"));
            pm.hienThiThongTin();
            System.out.println();
            xd.hienThiThongTin();

            System.out.println();
            System.out.println("Thử nhập sai ngày cho PM02 (10/11/2026 đến 01/10/2026)");
            new DuAnPhanMem(
                    "PM02",
                    "Dự án sai ngày",
                    100000000,
                    LocalDate.of(2026, 11, 10),
                    LocalDate.of(2026, 10, 1),
                    "Java",
                    3,
                    10000000
            );
        } catch (IllegalArgumentException ex) {
            System.out.println("Đã từ chối PM02. " + ex.getMessage());
        }
    }
}