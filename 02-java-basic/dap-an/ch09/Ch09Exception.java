package javabasic.ch09;

import java.util.List;

/** ĐÁP ÁN chương 9 – thử tự làm trước khi xem! */
public class Ch09Exception {

    public static int parseIntAnToan(String s, int macDinh) {
        try {
            return Integer.parseInt(s); // s == null cũng ném NumberFormatException
        } catch (NumberFormatException e) {
            return macDinh;
        }
    }

    public static double chia(double tu, double mau) {
        if (mau == 0) throw new IllegalArgumentException("Mau so phai khac 0");
        return tu / mau;
    }

    public static class SoDuKhongDuException extends Exception {
        private final double thieu;

        public SoDuKhongDuException(double thieu) {
            super("Thieu " + thieu);
            this.thieu = thieu;
        }

        public double getThieu() {
            return thieu;
        }
    }

    public static double rut(double soDu, double soTien) throws SoDuKhongDuException {
        if (soTien > soDu) throw new SoDuKhongDuException(soTien - soDu);
        return soDu - soTien;
    }

    public static void chayCoDong(List<String> log, boolean nemLoi) {
        log.add("mo");
        try {
            if (nemLoi) throw new IllegalStateException("loi");
            log.add("lam");
        } finally {
            log.add("dong"); // chạy trong MỌI trường hợp
        }
    }

    /**
     * Bài 5 (bổ sung từ Automation Coach M1 – Error vs Exception): Error (OutOfMemoryError...) KHÔNG phải Exception;
     * cả hai là anh em dưới Throwable. Viết method ghi log vào StringBuilder:
     *   try { throw new OutOfMemoryError("Heap exhausted"); }
     *   catch (Exception e) { log.append("Caught Exception;"); }   // KHÔNG bắt được Error nên dòng này không chạy
     *   finally { log.append("Cleanup;"); }                        // finally LUÔN chạy
     * Error vẫn bay ra khỏi method (test dùng assertThrows(OutOfMemoryError.class, ...)); log chỉ có "Cleanup;".
     */
    public static void chayDemoError(StringBuilder log) {
        try {
            throw new OutOfMemoryError("Heap exhausted");
        } catch (Exception e) {
            log.append("Caught Exception;");
        } finally {
            log.append("Cleanup;");
        }
    }

    /**
     * Bài 6 (checked hay unchecked?): true nếu loại exception là CHECKED (bắt buộc throws/try-catch).
     * Checked = con của Exception nhưng KHÔNG phải con của RuntimeException (vd IOException).
     * Unchecked = RuntimeException và con (IllegalArgumentException, NullPointerException...), hoặc Error.
     * Gợi ý: Exception.class.isAssignableFrom(type) và RuntimeException.class.isAssignableFrom(type).
     */
    public static boolean laChecked(Class<? extends Throwable> type) {
        return Exception.class.isAssignableFrom(type) && !RuntimeException.class.isAssignableFrom(type);
    }

    /**
     * Bài 7 (gom lỗi): kiểm tra từng phần tử của fields; phần tử null hoặc rỗng thì ghi lỗi "<chỉ số>: empty".
     * KHÔNG ném ngay ở phần tử đầu tiên; GOM hết, SAU vòng lặp nếu có lỗi mới throw
     * new IllegalArgumentException(String.join("\n", errors)). Người gọi thấy HẾT lỗi một lần.
     * Ví dụ: ["a", "", null] -> ném lỗi có message "1: empty\n2: empty"
     */
    public static void kiemTraTatCa(List<String> fields) {
        List<String> errors = new java.util.ArrayList<>();
        for (int i = 0; i < fields.size(); i++) {
            String f = fields.get(i);
            if (f == null || f.isEmpty()) {
                errors.add(i + ": empty");
            }
        }
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("\n", errors));
        }
    }
}
