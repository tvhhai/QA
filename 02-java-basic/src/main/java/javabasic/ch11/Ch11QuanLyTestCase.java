package javabasic.ch11;

import java.util.List;
import java.util.Optional;

/**
 * CHƯƠNG 11 – BÀI TỔNG HỢP: Mini "Test Case Manager" (đúng thứ một QA hay dùng).
 * Kết hợp: class + đóng gói, enum, List, Map/Stream, Optional, Exception.
 * Chạy:  mvn test -Dtest=Ch11QuanLyTestCaseTest
 */
public class Ch11QuanLyTestCase {

    public enum Status { PASS, FAIL, SKIP }

    /** Cho sẵn – KHÔNG sửa. Một test case có mã (id), tên và trạng thái. */
    public static class TestCase {
        private final String id;
        private final String ten;
        private final Status status;

        public TestCase(String id, String ten, Status status) {
            this.id = id;
            this.ten = ten;
            this.status = status;
        }

        public String getId() { return id; }
        public String getTen() { return ten; }
        public Status getStatus() { return status; }
    }

    /**
     * Trình quản lý. Tự khai báo field (gợi ý: một List<TestCase>).
     */
    public static class QuanLy {
        // TODO: field lưu danh sách test case

        /** Bài 1: Thêm test case. Nếu id đã tồn tại -> ném IllegalArgumentException("Trung id: " + id). */
        public void them(TestCase tc) {
            throw new UnsupportedOperationException("TODO Bai 1");
        }

        /** Số test case hiện có. */
        public int soLuong() {
            throw new UnsupportedOperationException("TODO Bai 1");
        }

        /** Bài 2: Tìm theo id. Không thấy -> Optional.empty(). */
        public Optional<TestCase> timTheoId(String id) {
            throw new UnsupportedOperationException("TODO Bai 2");
        }

        /** Bài 3: Lọc theo trạng thái, giữ thứ tự thêm vào. */
        public List<TestCase> locTheoStatus(Status status) {
            throw new UnsupportedOperationException("TODO Bai 3");
        }

        /**
         * Bài 4: Tỉ lệ PASS (%) = số PASS / TỔNG số test case * 100 (SKIP vẫn nằm trong tổng).
         * Danh sách rỗng -> 0.0 (đừng để chia cho 0).
         * Ví dụ: 2 PASS, 1 FAIL, 1 SKIP -> 50.0
         */
        public double tyLePass() {
            throw new UnsupportedOperationException("TODO Bai 4");
        }

        /**
         * Bài 5: Báo cáo một dòng đúng định dạng:
         *   "Tong: 4 | PASS: 2 | FAIL: 1 | SKIP: 1 | Ty le PASS: 50.0%"
         */
        public String baoCao() {
            throw new UnsupportedOperationException("TODO Bai 5");
        }
    }
}
