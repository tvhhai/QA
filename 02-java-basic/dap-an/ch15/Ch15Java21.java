package javabasic.ch15;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/** ĐÁP ÁN chương 15 – thử tự làm trước khi xem! */
public class Ch15Java21 {

    public static String moTa(Object o) {
        if (o instanceof Integer i) return "so nguyen " + i;
        if (o instanceof String s) return "chuoi dai " + s.length();
        return "khac";
    }

    public sealed interface HinhDang permits Tron, ChuNhat, TamGiac {}

    public record Tron(double banKinh) implements HinhDang {}

    public record ChuNhat(double dai, double rong) implements HinhDang {}

    public record TamGiac(double day, double cao) implements HinhDang {}

    public static double dienTich(HinhDang h) {
        return switch (h) { // không cần default: sealed đảm bảo đã đủ nhánh
            case Tron t -> Math.PI * t.banKinh() * t.banKinh();
            case ChuNhat c -> c.dai() * c.rong();
            case TamGiac g -> g.day() * g.cao() / 2;
        };
    }

    public record Diem(int x, int y) {}

    public static String phanLoai(Object o) {
        return switch (o) {
            case null -> "null";
            case Diem(int x, int y) when x == 0 && y == 0 -> "goc toa do";
            case Diem(int x, int y) when x == 0 || y == 0 -> "tren truc";
            case Diem d -> "diem thuong";
            default -> "khong phai diem";
        };
    }

    public static <T> T phanTuCuoi(List<T> ds) {
        return ds.getLast();
    }

    public static <T> List<T> dao(List<T> ds) {
        return new ArrayList<>(ds.reversed());
    }

    public static int demSongSong(int soLuong) {
        AtomicInteger dem = new AtomicInteger();
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < soLuong; i++) {
                pool.submit(dem::incrementAndGet);
            }
        } // close() chờ mọi tác vụ xong
        return dem.get();
    }

    public static List<Integer> binhPhuongSongSong(List<Integer> ds) {
        List<CompletableFuture<Integer>> futures = ds.stream()
                .map(n -> CompletableFuture.supplyAsync(() -> n * n))
                .toList(); // tạo hết các future trước (chạy song song)
        return futures.stream().map(CompletableFuture::join).toList();
    }

    /**
     * Bài 7 (bổ sung từ Automation Coach M1 – property truyền bằng -D): đọc property "app.region"; không có thì dùng macDinh.
     * Truyền từ dòng lệnh: mvn test -Dapp.region=apac   (hoặc java -Dapp.region=apac ...).
     * System.getProperty(key, macDinh): có -D thì lấy giá trị đó, không có thì lấy mặc định.
     */
    public static String docVungHoacMacDinh(String macDinh) {
        return System.getProperty("app.region", macDinh);
    }

    /**
     * Bài 8 (ThreadLocal): mỗi thread có BẢN RIÊNG của giá trị — dùng giữ traceId của từng request để các request
     * chạy song song không ghi đè lẫn nhau (biến static thường thì DÙNG CHUNG nên lẫn lộn).
     *
     * Quan trọng: server dùng THREAD POOL (thread được tái sử dụng), nên cuối request phải gọi clear() (remove)
     * trong finally. Không thì request sau đọc nhầm traceId cũ và giữ rác trong bộ nhớ (memory leak).
     * Cần làm: setTraceId -> set(id); getTraceId -> get(); clear -> remove().
     */
    public static class NguCanhRequest {
        private static final ThreadLocal<String> CURRENT_TRACE_ID = new ThreadLocal<>();

        public static void setTraceId(String id) {
            CURRENT_TRACE_ID.set(id);
        }

        public static String getTraceId() {
            return CURRENT_TRACE_ID.get();
        }

        public static void clear() {
            CURRENT_TRACE_ID.remove();
        }
    }
}
