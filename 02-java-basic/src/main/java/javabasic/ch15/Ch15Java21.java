package javabasic.ch15;

import java.util.List;

/**
 * CHƯƠNG 15 – Java 17 → 21: instanceof pattern, sealed, pattern matching cho switch, record pattern,
 * sequenced collections, virtual threads, CompletableFuture.
 * Cần JDK 21 trở lên.  Chạy:  mvn test -Dtest=Ch15Java21Test
 */
public class Ch15Java21 {

    /**
     * Bài 1 (instanceof pattern, Java 16): mô tả object:
     *   Integer  -> "so nguyen " + giá trị       (ví dụ "so nguyen 5")
     *   String   -> "chuoi dai " + độ dài        (ví dụ "chuoi dai 3")
     *   còn lại (kể cả null) -> "khac"
     * Viết: if (o instanceof Integer i) { ... }  – không cần ép kiểu thủ công.
     */
    public static String moTa(Object o) {
        throw new UnsupportedOperationException("TODO Bai 1");
    }

    /** sealed (cho sẵn): CHỈ ba hình sau là con của HinhDang -> trình biên dịch biết danh sách đầy đủ. */
    public sealed interface HinhDang permits Tron, ChuNhat, TamGiac {}

    public record Tron(double banKinh) implements HinhDang {}

    public record ChuNhat(double dai, double rong) implements HinhDang {}

    public record TamGiac(double day, double cao) implements HinhDang {}

    /**
     * Bài 2 (switch pattern matching, Java 21): diện tích của hình.
     *   Tron: PI*r*r;  ChuNhat: dai*rong;  TamGiac: day*cao/2
     * Dùng switch (h) { case Tron t -> ...; case ChuNhat c -> ...; case TamGiac g -> ...; }
     * KHÔNG cần nhánh default: vì HinhDang là sealed nên switch đã "đủ" – thêm hình mới mà quên xử lý là lỗi biên dịch!
     */
    public static double dienTich(HinhDang h) {
        throw new UnsupportedOperationException("TODO Bai 2");
    }

    /** record cho sẵn: một điểm. */
    public record Diem(int x, int y) {}

    /**
     * Bài 3 (record pattern + guard + case null, Java 21): phân loại object bằng MỘT switch:
     *   null                                   -> "null"
     *   Diem(0, 0)                             -> "goc toa do"
     *   Diem(int x, int y) khi x == 0 || y == 0 -> "tren truc"
     *   Diem bất kỳ khác                       -> "diem thuong"
     *   mọi thứ khác                           -> "khong phai diem"
     * Gợi ý cú pháp: case Diem(int x, int y) when x == 0 || y == 0 -> ...
     * Chú ý THỨ TỰ các case: case cụ thể phải đứng trước case chung.
     */
    public static String phanLoai(Object o) {
        throw new UnsupportedOperationException("TODO Bai 3");
    }

    /**
     * Bài 4 (Sequenced Collections, Java 21): List giờ có getFirst(), getLast(), reversed().
     * (a) phanTuCuoi: trả phần tử cuối bằng getLast() (list rỗng -> NoSuchElementException, tự nhiên).
     * (b) dao: trả MỘT DANH SÁCH MỚI (ArrayList) là bản đảo của ds, bằng reversed().  Không sửa ds.
     */
    public static <T> T phanTuCuoi(List<T> ds) {
        throw new UnsupportedOperationException("TODO Bai 4a");
    }

    public static <T> List<T> dao(List<T> ds) {
        throw new UnsupportedOperationException("TODO Bai 4b");
    }

    /**
     * Bài 5 (virtual threads, Java 21): chạy soLuong tác vụ "song song", mỗi tác vụ tăng bộ đếm chung 1 lần, rồi trả giá trị cuối.
     * Dùng:  try (var pool = Executors.newVirtualThreadPerTaskExecutor()) { ... pool.submit(...) ... }
     * Bộ đếm chung phải an toàn đa luồng -> AtomicInteger.incrementAndGet().
     * Khi thoát khối try, pool.close() tự CHỜ mọi tác vụ xong rồi mới đi tiếp.
     * demSongSong(1000) phải luôn trả đúng 1000.
     */
    public static int demSongSong(int soLuong) {
        throw new UnsupportedOperationException("TODO Bai 5");
    }

    /**
     * Bài 6 (CompletableFuture): bình phương từng số, mỗi số tính ở một tác vụ bất đồng bộ; kết quả GIỮ ĐÚNG THỨ TỰ đầu vào.
     * Gợi ý: ds.stream().map(n -> CompletableFuture.supplyAsync(() -> n * n)).toList()
     *        rồi (tạo list riêng) .map(CompletableFuture::join) để lấy kết quả.
     * Lưu ý: TẠO hết future trước rồi mới join – nếu vừa tạo vừa join trong cùng một stream lười, các tác vụ sẽ chạy tuần tự.
     */
    public static List<Integer> binhPhuongSongSong(List<Integer> ds) {
        throw new UnsupportedOperationException("TODO Bai 6");
    }
}
