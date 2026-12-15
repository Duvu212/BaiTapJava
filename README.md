# Quản lý dự án phần mềm và xây dựng

Mở thư mục **DuAn** bằng NetBeans, chọn JDK 21 trở lên và nhấn F6 để chạy lớp **Demo**. Mã nguồn dùng UTF-8 và thư viện chuẩn Java. Nếu vừa sửa mã, hãy chạy lại trong NetBeans để xem bản mới.

Trên Windows, giải nén rồi nhấp đúp **Chay.bat**. Khi tải mã nguồn từ GitHub, hãy cài JDK 21 trở lên và kiểm tra lệnh `javac -version`. Nếu thư mục có sẵn QuanLyDuAn.jar, tập lệnh sẽ chạy tệp đó. Dùng phông chữ hỗ trợ tiếng Việt và cửa sổ rộng khoảng 80 ký tự.

## Trình bày trong 3 phút

1. **Chọn 1.** “Em đặt mã, tên, kinh phí và thời gian ở lớp trừu tượng DuAn. Hai lớp con cùng ghi đè tinhTongChiPhi(). Khi duyệt mảng DuAn, Java gọi cách tính tương ứng với từng đối tượng.” Chỉ vào hai khoản phí khác nhau trên màn hình.
2. **Chọn 2.** “Hai loại dự án cùng thực hiện hợp đồng IAction thông qua lớp cha. Sau hai trường hợp hợp lệ, em cố ý tạo PM02 có ngày kết thúc trước ngày bắt đầu.” Chương trình bắt ngoại lệ và trở về menu. Đây là tình huống minh họa.
3. **Chọn 3 rồi 8.** “Em dùng ArrayList để quản lý cả hai loại dự án. TH3 bổ sung phụ phí theo nhân sự hoặc diện tích.” Giải thích hai dòng phép nhân trong bảng dưới.
4. **Chọn 4** để lưu văn bản. Chọn **3**, nhập **PM01**, chọn **2** để xem dự án còn lại. Chọn **5** rồi gõ **c** để khôi phục cả hai. Chọn **6** và **7** để minh họa tệp nhị phân. Trả lời **c** nếu đồng ý ghi đè hoặc thay danh sách, **k** để hủy.
5. **Chọn 0** về menu chính. Dữ liệu TH3 còn trong phiên làm việc. Chọn **0** lần nữa để thoát. Hãy lưu trước khi thoát nếu muốn dùng lại.

| Dự án | Kinh phí gốc + phí riêng (TH1, TH2) | Phụ phí TH3 | Tổng TH3 |
|---|---:|---:|---:|
| PM01 | 120.000.000 + 25.000.000 | 5 × 5.000 | 145.025.000 đ |
| XD01 | 500.000.000 + 180.000.000 | 1.500 × 200 | 680.300.000 đ |
| **Cộng** | **825.000.000** | **325.000** | **825.325.000 đ** |

Các đơn giá minh họa giữ nguyên từ mã ban đầu. TH3 tách thao tác tệp vào IAction, IManagement kế thừa IAction và Management thực hiện IManagement. Hai interface cùng tên IAction ở TH2 và th3 thuộc hai package riêng.

## Thử nhập trực tiếp

Chọn TH3, chức năng 1. Nhập lần lượt mỗi giá trị trên một dòng.

```text
1
1
PM02
Quản lý thư viện
50000000
01/01/2027
30/06/2027
Java
3
2000000
```

Kết quả dự kiến là **52.015.000 đ**. Thử nhập lại mã pm02 hoặc ngày 31/02/2027 để kiểm tra thông báo. Không nhập dấu phân cách hàng nghìn. Ngày theo dd/MM/yyyy. Trường văn bản không chứa ký tự | vì đây là dấu phân cách trong duan.txt. Tệp cũ có ngày khác định dạng cần chuyển ngày trước khi nhập. Chương trình lưu vào thư mục làm việc và hiển thị đường dẫn sau khi lưu.

## Sơ đồ lớp và kiểm thử

Các sơ đồ tóm tắt lớp, thuộc tính và phương thức chính. Mở SVG bằng trình duyệt. Nguồn Graphviz nằm cạnh mỗi sơ đồ. Bản StarUML ban đầu nằm trong UML/BanGoc để đối chiếu.

- [TH1](UML/TH1.svg)
- [TH2](UML/TH2.svg)
- [TH3](UML/TH3.svg)

Trong NetBeans, mở Test Packages, chọn KiemThu.java rồi nhấn Shift+F6. Có thể chạy bằng lệnh tại thư mục DuAn với JDK 21.

```sh
javac -encoding UTF-8 -d build/classes src/*.java src/common/*.java src/duan/*.java src/TH2/*.java src/th3/*.java test/KiemThu.java
java -cp build/classes KiemThu
java -cp build/classes Demo
```
