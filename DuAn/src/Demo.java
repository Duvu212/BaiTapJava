import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var projects = new java.util.ArrayList<th3.DuAn>();
        while (true) {
            System.out.println("""

                    QUẢN LÝ DỰ ÁN | BÀI TẬP LỚN JAVA
                    1. TH1   Kế thừa và đa hình
                    2. TH2   Interface IAction và xử lý ngoại lệ
                    3. TH3   Quản lý danh sách và lưu tệp
                    0. Kết thúc
                    """);
            System.out.print("Chọn bài: ");
            if (!sc.hasNextLine()) return;
            switch (sc.nextLine().strip()) {
                case "1" -> duan.Main.main(args);
                case "2" -> TH2.Main.main(args);
                case "3" -> th3.MainConsole.run(sc, projects);
                case "0" -> { return; }
                default -> System.out.println("Hãy chọn 0, 1, 2 hoặc 3.");
            }
        }
    }
}
