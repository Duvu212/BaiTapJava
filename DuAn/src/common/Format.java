package common;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.*;
import java.util.Locale;

public final class Format {
    private Format() {}
    public static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    public static String number(double value) {
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.forLanguageTag("vi-VN"));
        fmt.setMaximumFractionDigits(10);
        return fmt.format(value);
    }

    public static String money(double value) {
        return number(value) + " đ";
    }

    public static String text(String value, String field) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException(field + " không được để trống.");
        if (value.matches("(?s).*([|]|\\R).*"))
            throw new IllegalArgumentException(field + " không được chứa dấu | hoặc xuống dòng.");
        return value.strip();
    }

    public static LocalDate date(String value) {
        try {
            LocalDate d = LocalDate.parse(text(value, "Ngày"), DATE);
            if (d.getYear() > 0 && d.getYear() <= 9999) return d;
        } catch (DateTimeParseException ignored) {
            // Chuyển lỗi định dạng sang hướng dẫn nhập liệu.
        }
        throw new IllegalArgumentException("Ngày không hợp lệ. Hãy nhập theo mẫu 25/12/2026.");
    }
}
