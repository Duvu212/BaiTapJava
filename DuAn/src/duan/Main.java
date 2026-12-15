package duan;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DuAn pm = new DuAnPhanMem(
                "PM01",
                "He thong Quan ly Benh vien",
                120000000,
                LocalDate.of(2026, 3, 1),
                LocalDate.of(2026, 10, 30),
                "Java Spring Boot & React",
                5,
                25000000
        );

        DuAn xd = new DuAnXayDung(
                "XD01",
                "Khu Nha o Xa hoi Ha Noi",
                500000000,
                LocalDate.of(2026, 4, 15),
                LocalDate.of(2026, 12, 20),
                "Dong Anh, Ha Noi",
                1500.0,
                180000000
        );

        DuAn[] danhSachDuAn = {pm, xd};
        for (DuAn da : danhSachDuAn) {
            System.out.println(da);
            System.out.printf(" -> Tong chi phi du kien: %,.0f VND%n", da.tinhTongChiPhi());
        }
    }
}