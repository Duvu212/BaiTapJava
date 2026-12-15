package th3;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class MainConsole {
    public static void main(String[] args) {
        run(new Scanner(System.in), new ArrayList<>());
    }

    public static void run(Scanner sc, ArrayList<DuAn> list) {
        Management mg = new Management(sc);
        while (true) {
            try {
                mg.menu();
                String choice = mg.ask("Chọn chức năng");
                switch (choice) {
                    case "1" -> mg.input(list);
                    case "2" -> mg.print(list);
                    case "3" -> {
                        String id = mg.ask("Mã cần xóa");
                        System.out.println(mg.remove(list, id) ? "Đã xóa " + id : "Không tìm thấy " + id);
                    }
                    case "4", "5", "6", "7" -> {
                        boolean txt = choice.equals("4") || choice.equals("5");
                        String file = txt ? "duan.txt" : "duan.dat";
                        if (choice.equals("4") || choice.equals("6")) {
                            if (Files.exists(Path.of(file)) && !confirm(mg, "Ghi đè " + file)) continue;
                            mg.save(list, file, txt);
                            System.out.println("Đã lưu " + list.size() + " dự án vào " + Path.of(file).toAbsolutePath());
                        } else {
                            if (!Files.exists(Path.of(file))) {
                                System.out.println("Chưa có " + file + ". Hãy lưu trước khi đọc.");
                                continue;
                            }
                            if (!list.isEmpty() && !confirm(mg, "Thay danh sách hiện tại bằng " + file)) continue;
                            mg.load(list, file, txt);
                            System.out.println("Đã đọc " + list.size() + " dự án từ " + file);
                            mg.print(list);
                        }
                    }
                    case "8" -> mg.sample(list);
                    case "0" -> { return; }
                    default -> System.out.println("Hãy chọn từ 0 đến 8.");
                }
            } catch (NoSuchElementException e) {
                return;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Không thể thực hiện. " + e.getMessage());
            }
        }
    }

    private static boolean confirm(Management mg, String message) {
        return mg.ask(message + "? (c/k)").equalsIgnoreCase("c");
    }
}
