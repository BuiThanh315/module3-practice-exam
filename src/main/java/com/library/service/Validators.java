package com.library.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public final class Validators {
    private static final Pattern BORROW_CODE = Pattern.compile("^MS-[0-9]+$");
    private static final DateTimeFormatter VI_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Validators() {
    }

    public static String required(String value, String label, int maxLength) {
        String normalized = value == null ? "" : value.trim();
        if (normalized.isEmpty()) {
            throw new ValidationException(label + " không được để trống.");
        }
        if (normalized.length() > maxLength) {
            throw new ValidationException(label + " không được vượt quá " + maxLength + " ký tự.");
        }
        return normalized;
    }

    public static int positiveInt(String value, String label) {
        try {
            int number = Integer.parseInt(required(value, label, 12));
            if (number <= 0) {
                throw new ValidationException(label + " phải lớn hơn 0.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new ValidationException(label + " phải là số hợp lệ.");
        }
    }

    public static String borrowCode(String value) {
        String code = required(value, "Mã mượn sách", 20);
        if (!BORROW_CODE.matcher(code).matches()) {
            throw new ValidationException("Mã mượn sách phải đúng định dạng MS-XXXX, trong đó X là số nguyên dương.");
        }
        return code;
    }

    public static LocalDate returnDate(String value, LocalDate borrowDate) {
        LocalDate returnDate;
        try {
            returnDate = LocalDate.parse(required(value, "Ngày trả sách", 20), VI_DATE);
        } catch (DateTimeParseException e) {
            throw new ValidationException("Ngày trả sách phải đúng định dạng dd/MM/yyyy.");
        }
        if (returnDate.isBefore(borrowDate)) {
            throw new ValidationException("Ngày trả sách không được trước ngày mượn sách.");
        }
        return returnDate;
    }

    public static String formatDate(LocalDate date) {
        return date == null ? "" : date.format(VI_DATE);
    }
}
