package com.example.demo.utils;

public class FileValidator {

    // Regex để chỉ chấp nhận ký tự chữ, số, dấu chấm, gạch dưới, gạch ngang
    private static final String SAFE_FILENAME_PATTERN = "^[a-zA-Z0-9._-]+$";

    public static boolean isSafeFileName(String fileName) {
        return fileName != null && fileName.matches(SAFE_FILENAME_PATTERN);
    }

//    public static boolean isValidExtension(String fileName) {
//        // Nếu cần giới hạn loại file
//        String lower = fileName.toLowerCase();
//        return lower.endsWith(".pdf") || lower.endsWith(".docx") || lower.endsWith(".jpg"); // v.v.
//    }
}
