package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/** Ví dụ chương 15 – tính năng Java 17/21: pattern matching, sealed, switch pattern, virtual thread. */
public class ViDu15 {

    sealed interface HinhDang permits Tron, ChuNhat, TamGiac {}   // CHỈ ba con này
    record Tron(double banKinh) implements HinhDang {}
    record ChuNhat(double dai, double rong) implements HinhDang {}
    record TamGiac(double day, double cao) implements HinhDang {}

    static double dienTich(HinhDang h) {
        return switch (h) {                                   // switch trên KIỂU của object
            case Tron t -> Math.PI * t.banKinh() * t.banKinh();
            case ChuNhat c -> c.dai() * c.rong();
            case TamGiac g -> g.day() * g.cao() / 2;
        };                                                    // KHÔNG cần default
    }

    static String mota(Object o) {
        return switch (o) {
            case null -> "null";                                    // xử lý null ngay trong switch
            case Integer i when i > 100 -> "so lon " + i;           // điều kiện thêm
            case Integer i -> "so " + i;
            case String s -> "chuoi " + s;
            default -> "khac";
        };
    }

    record Diem(int x, int y) {}
    record Doan(Diem dau, Diem cuoi) {}

    static String loai(Object o) {
        return switch (o) {
            case Diem(int x, int y) when x == 0 && y == 0 -> "goc";
            case Diem(int x, int y) when x == 0 || y == 0 -> "tren truc";
            case Diem d -> "diem thuong";
            default -> "khong phai diem";
        };
    }

    static String kiemTra(Object o) {
        if (o instanceof String s && s.length() > 3) {   // kiểm tra + ép + đặt tên trong một bước
            return "chuoi dai: " + s;
        }
        return "khong khop";
    }

    public static void main(String[] args) throws Exception {
        vd("ch15#1", "instanceof pattern matching");
        System.out.println(kiemTra("Java21"));
        System.out.println(kiemTra("ab"));
        System.out.println(kiemTra(42));

        vd("ch15#2", "sealed interface + record");
        System.out.println("Các con của HinhDang: tron, chu nhat, tam giac (compiler biết hết)");

        vd("ch15#3", "switch pattern trên sealed");
        System.out.println(dienTich(new ChuNhat(2, 3)));
        System.out.println(dienTich(new TamGiac(4, 5)));
        System.out.printf(java.util.Locale.ROOT, "%.2f%n", dienTich(new Tron(1)));

        vd("ch15#4", "switch với guard (when) và null");
        for (Object o : new Object[] {null, 5, 500, "abc", 3.5}) {
            System.out.println(o + " -> " + mota(o));
        }

        vd("ch15#5", "Record pattern");
        System.out.println(loai(new Diem(0, 0)));
        System.out.println(loai(new Diem(0, 7)));
        System.out.println(loai(new Diem(2, 3)));
        System.out.println(loai("abc"));
        Object o = new Doan(new Diem(1, 2), new Diem(3, 4));
        if (o instanceof Doan(Diem(var x1, var y1), Diem(var x2, var y2))) {   // lấy luôn các trường bên trong
            System.out.println("đoạn từ (" + x1 + "," + y1 + ") đến (" + x2 + "," + y2 + ")");
        }

        vd("ch15#6", "SequencedCollection (Java 21)");
        List<String> ds = new ArrayList<>(List.of("a", "b", "c"));
        System.out.println(ds.getFirst());
        System.out.println(ds.getLast());
        ds.addFirst("z");
        ds.removeLast();
        System.out.println(ds);
        var dao = ds.reversed();           // VIEW đảo ngược (không sao chép)
        System.out.println(dao);
        ds.add("moi");
        System.out.println("đổi ds thì view đổi theo: " + dao);
        System.out.println("bản sao độc lập: " + new ArrayList<>(ds.reversed()));

        vd("ch15#7", "Virtual threads");
        AtomicInteger dem = new AtomicInteger();               // đếm an toàn đa luồng
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1000; i++) {
                pool.submit(dem::incrementAndGet);             // mỗi tác vụ một virtual thread
            }
        }                                                      // thoát try: tự CHỜ mọi tác vụ xong
        System.out.println(dem.get());
        Thread.startVirtualThread(() -> System.out.println("xin chao")).join();

        vd("ch15#8", "CompletableFuture");
        CompletableFuture<Integer> f = CompletableFuture.supplyAsync(() -> 21)   // chạy nền
                .thenApply(n -> n * 2);                                          // biến đổi khi có kết quả
        System.out.println(f.join());                                            // chờ và lấy
        var a = CompletableFuture.supplyAsync(() -> "a");
        var b = CompletableFuture.supplyAsync(() -> "b");
        CompletableFuture.allOf(a, b).join();                                    // chờ tất cả
        System.out.println(a.join() + b.join());
    }
}
