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
}
