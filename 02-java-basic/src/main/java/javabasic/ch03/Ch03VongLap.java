package javabasic.ch03;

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
}
