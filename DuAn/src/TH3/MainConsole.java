package th3;

import java.util.ArrayList;
import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        IManagement mg = new Management();
        ArrayList<DuAn> danhSach = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        final String TEXT_FILE = "duan.txt";
        final String BIN_FILE = "duan.dat";

        boolean running = true;
        while (running) {
            try {
                mg.menu();
                System.out.print("Nhap lua chon: ");
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1:
                        mg.input(danhSach);
                        break;
                    case 2:
                        mg.print(danhSach);
                        break;
                    case 3:
                        System.out.print("Nhap ma du an can xoa: ");
                        String maXoa = sc.nextLine();
                        boolean removed = mg.remove(danhSach, maXoa);
                        System.out.println(removed ? "Da xoa du an." : "Khong tim thay ma du an.");
                        break;
                    case 4:
                        mg.save(danhSach, TEXT_FILE, true);
                        break;
                    case 5:
                        mg.load(danhSach, TEXT_FILE, true);
                        break;
                    case 6:
                        mg.save(danhSach, BIN_FILE, false);
                        break;
                    case 7:
                        mg.load(danhSach, BIN_FILE, false);
                        break;
                    case 0:
                        running = false;
                        System.out.println("Ket thuc chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi nhap so: Vui long nhap dung dinh dang so.");
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
        sc.close();
    }
}