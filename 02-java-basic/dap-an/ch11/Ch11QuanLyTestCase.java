package javabasic.ch11;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** ĐÁP ÁN chương 11 – thử tự làm trước khi xem! */
public class Ch11QuanLyTestCase {

    public enum Status { PASS, FAIL, SKIP }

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

    public static class QuanLy {
        private final List<TestCase> ds = new ArrayList<>();

        public void them(TestCase tc) {
            if (timTheoId(tc.getId()).isPresent()) {
                throw new IllegalArgumentException("Trung id: " + tc.getId());
            }
            ds.add(tc);
        }

        public int soLuong() {
            return ds.size();
        }

        public Optional<TestCase> timTheoId(String id) {
            return ds.stream().filter(tc -> tc.getId().equals(id)).findFirst();
        }

        public List<TestCase> locTheoStatus(Status status) {
            return ds.stream().filter(tc -> tc.getStatus() == status).toList();
        }

        public double tyLePass() {
            if (ds.isEmpty()) return 0.0;
            return locTheoStatus(Status.PASS).size() * 100.0 / ds.size();
        }

        public String baoCao() {
            return "Tong: " + soLuong()
                    + " | PASS: " + locTheoStatus(Status.PASS).size()
                    + " | FAIL: " + locTheoStatus(Status.FAIL).size()
                    + " | SKIP: " + locTheoStatus(Status.SKIP).size()
                    + " | Ty le PASS: " + tyLePass() + "%";
        }
    }
}
