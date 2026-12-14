package javabasic.ch03;

import java.util.List;

/** ĐÁP ÁN chương 3 – thử tự làm trước khi xem! */
public class Ch03VongLap {

    public static int tongTu1DenN(int n) {
        int tong = 0;
        for (int i = 1; i <= n; i++) {
            tong += i;
        }
        return tong;
    }

    public static long giaiThua(int n) {
        if (n < 0) throw new IllegalArgumentException("n phai >= 0");
        long kq = 1;
        for (int i = 2; i <= n; i++) {
            kq *= i;
        }
        return kq;
    }

    public static boolean laSoNguyenTo(int n) {
        if (n < 2) return false;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) return false; // gặp ước số -> dừng ngay
        }
        return true;
    }

    public static String fizzBuzz(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(',');
            if (i % 15 == 0) sb.append("FizzBuzz");
            else if (i % 3 == 0) sb.append("Fizz");
            else if (i % 5 == 0) sb.append("Buzz");
            else sb.append(i);
        }
        return sb.toString();
    }

    public static int tongChuSo(int n) {
        int tong = 0;
        while (n > 0) {
            tong += n % 10; // lấy chữ số cuối
            n /= 10;        // bỏ chữ số cuối
        }
        return tong;
    }

    public static long fibonacci(int n) {
        long truoc = 0, sau = 1;
        for (int i = 0; i < n; i++) {
            long tiep = truoc + sau;
            truoc = sau;
            sau = tiep;
        }
        return truoc;
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1 – trace break/continue): vòng for i = 0..4, mỗi vòng:
     *  - i == 2 thì continue (bỏ qua vòng này, KHÔNG cộng, KHÔNG in)
     *  - i == 4 thì break (thoát hẳn vòng lặp)
     *  - ngược lại: sum += i và in "i " (có dấu cách phía sau)
     * Sau vòng lặp in "Done:" + sum. Trả về TOÀN BỘ chuỗi đã in. Kết quả mong đợi: "0 1 3 Done:4".
     *
     * continue = nhảy sang vòng kế; break = dừng cả vòng lặp.
     */
    public static String traceBreakContinue() {
        StringBuilder out = new StringBuilder();
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                continue;
            }
            if (i == 4) {
                break;
            }
            sum += i;
            out.append(i).append(' ');
        }
        out.append("Done:").append(sum);
        return out.toString();
    }

    /**
     * Bài 8 (switch fall-through): chạy đoạn
     *   switch (status) {
     *     case "PASSED":  print("P");
     *     case "FAILED":  print("F");
     *     case "SKIPPED": print("S"); break;
     *     default:        print("D");
     *   }
     * Trả về chuỗi được in. status = "FAILED" -> "FS"; "PASSED" -> "PFS"; "SKIPPED" -> "S"; khác -> "D".
     * Quên break thì chương trình "chạy tuột" xuống case bên dưới cho tới khi gặp break.
     */
    public static String traceSwitchFallThrough(String status) {
        StringBuilder out = new StringBuilder();
        switch (status) {
            case "PASSED":
                out.append("P");
            case "FAILED":
                out.append("F");
            case "SKIPPED":
                out.append("S");
                break;
            default:
                out.append("D");
        }
        return out.toString();
    }

    /**
     * Bài 9 (guard clause + unreachable code): tìm mã đơn ĐẦU TIÊN bắt đầu bằng prefix (sau khi trim).
     *  - Phần tử null hoặc rỗng/toàn khoảng trắng: BỎ QUA bằng continue (guard clause).
     *  - Không có cái nào khớp: throw new IllegalArgumentException("No matching order: " + prefix).
     * Ví dụ: ["", null, " ORD-7 ", "ORD-9"], "ORD" -> "ORD-7"
     *
     * Bẫy: KHÔNG viết "return ..." ngay sau "throw ..." – throw xong method đã thoát, dòng sau là
     * "unreachable statement" và javac báo lỗi biên dịch.
     */
    public static String timDonDauTien(List<String> maDon, String prefix) {
        for (String code : maDon) {
            if (code == null || code.isBlank()) {
                continue;
            }
            String trimmed = code.trim();
            if (trimmed.startsWith(prefix)) {
                return trimmed;
            }
        }
        throw new IllegalArgumentException("No matching order: " + prefix);
    }
}
