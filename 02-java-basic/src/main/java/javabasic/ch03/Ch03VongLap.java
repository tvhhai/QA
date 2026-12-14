package javabasic.ch03;

import java.util.List;

/**
 * CHƯƠNG 3 – Vòng lặp for / while / do-while, break / continue.
 * Chạy:  mvn test -Dtest=Ch03VongLapTest
 */
public class Ch03VongLap {

    /** Bài 1: Tổng 1 + 2 + ... + n. n <= 0 thì trả 0. Ví dụ: tongTu1DenN(5) -> 15 */
    public static int tongTu1DenN(int n) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: n! = 1 * 2 * ... * n.  0! = 1.  n < 0 -> ném IllegalArgumentException.
     * Ví dụ: giaiThua(5) -> 120.  Kiểu trả về là long vì giai thừa lớn rất nhanh.
     */
    public static long giaiThua(int n) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Số nguyên tố là số > 1 chỉ chia hết cho 1 và chính nó.
     * Ví dụ: 2, 3, 5, 7, 13 -> true;  0, 1, 4, 9, 15 -> false
     * Gợi ý: chỉ cần thử chia cho i từ 2 đến căn bậc hai của n.
     */
    public static boolean laSoNguyenTo(int n) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4: FizzBuzz từ 1 đến n, ghép bằng dấu phẩy (không có khoảng trắng).
     * Chia hết cho 3 -> "Fizz"; chia hết cho 5 -> "Buzz"; chia hết cho cả 3 và 5 -> "FizzBuzz"; còn lại là chính số đó.
     * Ví dụ: fizzBuzz(5) -> "1,2,Fizz,4,Buzz".  n <= 0 -> chuỗi rỗng "".
     */
    public static String fizzBuzz(int n) {
        throw new UnsupportedOperationException("TODO Bai 4");
    }

    /**
     * Bài 5: Tổng các chữ số của số nguyên không âm. Dùng while + % 10 và / 10.
     * Ví dụ: tongChuSo(12345) -> 15;  tongChuSo(0) -> 0
     */
    public static int tongChuSo(int n) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6: Số Fibonacci thứ n (dùng vòng lặp, KHÔNG đệ quy): F0=0, F1=1, Fn = F(n-1) + F(n-2).
     * Ví dụ: fibonacci(0)=0, fibonacci(1)=1, fibonacci(10)=55
     */
    public static long fibonacci(int n) {
        throw new UnsupportedOperationException("TODO Bai 6");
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
        throw new UnsupportedOperationException("TODO Bai 7");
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
        throw new UnsupportedOperationException("TODO Bai 8");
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
        throw new UnsupportedOperationException("TODO Bai 9");
    }
}
