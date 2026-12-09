package th3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Management implements IManagement {
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void menu() {
        System.out.println("\n================ QUAN LY DU AN (TH3) ================");
        System.out.println("1. Nhap danh sach du an");
        System.out.println("2. In danh sach du an");
        System.out.println("3. Xoa du an theo ma");
        System.out.println("4. Ghi danh sach ra file van ban (.txt)");
        System.out.println("5. Doc danh sach tu file van ban (.txt)");
        System.out.println("6. Ghi danh sach ra file nhi phan (.dat)");
        System.out.println("7. Doc danh sach tu file nhi phan (.dat)");
        System.out.println("0. Thoat chuong trinh");
        System.out.println("======================================================");
    }

    @Override
    public void input(ArrayList<DuAn> list) throws Exception {
        if (list == null) {
            throw new Exception("Danh sach khong duoc null.");
        }
        System.out.print("Nhap so luong du an can them: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        if (n <= 0) {
            throw new Exception("So luong phai lon hon 0.");
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap du an thu " + (i + 1) + " ---");
            System.out.println("Chon loai: 1. Du an phan mem | 2. Du an xay dung");
            System.out.print("Lua chon: ");
            int type = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Ma du an: ");
            String ma = sc.nextLine();
            System.out.print("Ten du an: ");
            String ten = sc.nextLine();
            System.out.print("Kinh phi: ");
            double kinhPhi = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Ngay bat dau: ");
            String ngayBD = sc.nextLine();
            System.out.print("Ngay ket thuc: ");
            String ngayKT = sc.nextLine();

            if (type == 1) {
                System.out.print("Cong nghe chinh: ");
                String cn = sc.nextLine();
                System.out.print("So luong dev: ");
                int soDev = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Chi phi license: ");
                double license = Double.parseDouble(sc.nextLine().trim());

                DuAn pm = new DuAnPhanMem(ma, ten, kinhPhi, ngayBD, ngayKT, cn, soDev, license);
                add(list, pm);
            } else if (type == 2) {
                System.out.print("Dia diem thi cong: ");
                String diaDiem = sc.nextLine();
                System.out.print("Dien tich (m2): ");
                double dienTich = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Phi vat lieu: ");
                double vatLieu = Double.parseDouble(sc.nextLine().trim());

                DuAn xd = new DuAnXayDung(ma, ten, kinhPhi, ngayBD, ngayKT, diaDiem, dienTich, vatLieu);
                add(list, xd);
            } else {
                throw new Exception("Loai du an khong hop le.");
            }
        }
    }

    @Override
    public void add(ArrayList<DuAn> list, DuAn duAn) throws Exception {
        if (list == null || duAn == null) {
            throw new Exception("Danh sach hoac du an khong hop le.");
        }
        for (DuAn item : list) {
            if (item.getMaDuAn().equalsIgnoreCase(duAn.getMaDuAn())) {
                throw new Exception("Trung ma du an: " + duAn.getMaDuAn());
            }
        }
        list.add(duAn);
    }

    @Override
    public boolean remove(ArrayList<DuAn> list, String maDuAn) throws Exception {
        if (list == null) {
            throw new Exception("Danh sach khong ton tai.");
        }
        if (maDuAn == null || maDuAn.trim().isEmpty()) {
            throw new Exception("Ma du an can xoa khong duoc de trong.");
        }
        return list.removeIf(item -> item.getMaDuAn().equalsIgnoreCase(maDuAn.trim()));
    }

    @Override
    public void print(ArrayList<DuAn> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Danh sach du an dang rong.");
            return;
        }
        System.out.println("\n--- DANH SACH DU AN ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i).toString());
        }
    }

    @Override
    public void save(ArrayList<DuAn> list, String fileName, boolean isText) throws Exception {
        if (list == null) {
            throw new Exception("Danh sach khong duoc null.");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new Exception("Ten file khong duoc de trong.");
        }

        if (isText) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName.trim()))) {
                for (DuAn da : list) {
                    bw.write(da.toDataString());
                    bw.newLine();
                }
            }
            System.out.println("Da ghi file van ban thanh cong: " + fileName);
        } else {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName.trim()))) {
                oos.writeObject(list);
            }
            System.out.println("Da ghi file nhi phan thanh cong: " + fileName);
        }
    }

    @Override
    public void load(ArrayList<DuAn> list, String fileName, boolean isText) throws Exception {
        if (list == null) {
            throw new Exception("Danh sach khong duoc null.");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new Exception("Ten file khong duoc de trong.");
        }

        if (isText) {
            ArrayList<DuAn> loaded = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(fileName.trim()))) {
                String line;
                int lineNum = 0;
                while ((line = br.readLine()) != null) {
                    lineNum++;
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split("\\|");
                    String type = parts[0].trim();

                    if ("PM".equals(type)) {
                        if (parts.length != 9) {
                            throw new Exception("Sai dinh dang du lieu phan mem tai dong " + lineNum);
                        }
                        DuAn pm = new DuAnPhanMem(
                            parts[1],
                            parts[2],
                            Double.parseDouble(parts[3].trim()),
                            parts[4],
                            parts[5],
                            parts[6],
                            Integer.parseInt(parts[7].trim()),
                            Double.parseDouble(parts[8].trim())
                        );
                        loaded.add(pm);
                    } else if ("XD".equals(type)) {
                        if (parts.length != 9) {
                            throw new Exception("Sai dinh dang du lieu xay dung tai dong " + lineNum);
                        }
                        DuAn xd = new DuAnXayDung(
                            parts[1],
                            parts[2],
                            Double.parseDouble(parts[3].trim()),
                            parts[4],
                            parts[5],
                            parts[6],
                            Double.parseDouble(parts[7].trim()),
                            Double.parseDouble(parts[8].trim())
                        );
                        loaded.add(xd);
                    } else {
                        throw new Exception("Khong ro loai du an tai dong " + lineNum + ": " + type);
                    }
                }
            }
            list.clear();
            list.addAll(loaded);
            System.out.println("Da doc file van ban thanh cong: " + fileName);
        } else {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName.trim()))) {
                Object obj = ois.readObject();
                if (!(obj instanceof ArrayList<?>)) {
                    throw new Exception("Du lieu trong file nhi phan khong hop le.");
                }
                ArrayList<DuAn> loaded = new ArrayList<>();
                for (Object item : (ArrayList<?>) obj) {
                    if (!(item instanceof DuAn)) {
                        throw new Exception("Phan tu trong file nhi phan khong phai DuAn.");
                    }
                    loaded.add((DuAn) item);
                }
                list.clear();
                list.addAll(loaded);
            }
            System.out.println("Da doc file nhi phan thanh cong: " + fileName);
        }
    }
}