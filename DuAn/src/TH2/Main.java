package TH2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            IAction pm = new DuAnPhanMem(
                    "PM01",
                    "He thong Quan ly Benh vien",
                    120000000,
                    LocalDate.of(2026, 3, 1),
                    LocalDate.of(2026, 10, 30),
                    "Java Spring Boot & React",
                    5,
                    25000000
            );

            IAction xd = new DuAnXayDung(
                    "XD01",
                    "Khu Nha o Xa hoi Ha Noi",
                    500000000,
                    LocalDate.of(2026, 4, 15),
                    LocalDate.of(2026, 12, 20),
                    "Dong Anh, Ha Noi",
                    1500.0,
                    180000000
            );

            pm.hienThiThongTin();
            xd.hienThiThongTin();

            System.out.println();
            new DuAnPhanMem(
                    "PM02",
                    "Du an loi ngay",
                    100000000,
                    LocalDate.of(2026, 11, 10),
                    LocalDate.of(2026, 10, 1),
                    "Java",
                    3,
                    10000000
            );
        } catch (IllegalArgumentException ex) {
            System.out.println("Loi: " + ex.getMessage());
        }
    }
}