package coachm1.l03;

import java.util.List;

/**
 * LESSON 3 – Luồng điều khiển: guard clause, vòng lặp, break vs continue, code không thể tới (unreachable).
 * Chạy:  mvn test -Dtest=L03DieuKhienLuongTest
 */
public class L03DieuKhienLuong {

    /**
     * Bài 1 (trace break/continue): Chạy vòng for i = 0..4, mỗi vòng:
     *  - i == 2 thì continue (bỏ qua vòng này, KHÔNG cộng, KHÔNG in)
     *  - i == 4 thì break (thoát hẳn vòng lặp)
     *  - ngược lại: sum += i và in "i " (có dấu cách phía sau)
     * Sau vòng lặp in "Done:" + sum.
     * Trả về TOÀN BỘ chuỗi đã in ra. Kết quả mong đợi: "0 1 3 Done:4"
     *
     * Nhớ: continue = nhảy sang vòng kế tiếp; break = dừng cả vòng lặp.
     */
    public static String traceBreakContinue() {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /**
     * Bài 2: Tìm mã đơn đầu tiên bắt đầu bằng prefix (sau khi trim).
     *  - Phần tử null hoặc rỗng/toàn khoảng trắng: BỎ QUA (continue) – đây là "guard clause".
     *  - Tìm thấy thì return luôn mã đã trim.
     *  - Không có cái nào khớp: throw IllegalArgumentException("No matching order: " + prefix).
     * Ví dụ: ["", null, " ORD-7 ", "ORD-9"], "ORD" -> "ORD-7"
     *
     * Bẫy: KHÔNG viết "return ..." ngay sau "throw ..." – throw xong method thoát rồi, dòng sau là
     * "unreachable statement" và javac báo lỗi biên dịch.
     */
    public static String findFirstValidOrder(List<String> orderCodes, String prefix) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /**
     * Bài 3: Trả về chỉ số (0-based) của batch ĐẦU TIÊN chứa mã target; không có thì -1.
     * Ví dụ: [[ORD-10,ORD-20],[ORD-30],[ORD-20,ORD-40]], "ORD-20" -> 0
     *
     * Bẫy: nếu QUÊN break sau khi tìm thấy, vòng lặp chạy tiếp và ghi đè kết quả thành 2 (batch cuối)
     * -> sai "đầu tiên" và duyệt thừa. Ở đây dùng return luôn (hoặc break) để dừng ngay.
     */
    public static int findFirstBatchIndex(List<List<String>> batches, String target) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }
}
