package coachm1.l10;

/**
 * LESSON 10 – Maven (GAV, mvn clean package, -D) và ThreadLocal.
 * Chạy:  mvn test -Dtest=L10MavenThreadLocalTest
 */
public class L10MavenThreadLocal {

    /**
     * Bài 1: Toạ độ Maven (GAV): groupId:artifactId:version, ví dụ "com.acme.billing:invoice-engine:1.2.0".
     * Ba thứ này định danh DUY NHẤT một artifact trong repository (giống "địa chỉ" của thư viện).
     */
    public static String coordinates(String groupId, String artifactId, String version) {
        return groupId + ":" + artifactId + ":" + version;
    }

    /**
     * Bài 2: Tên file jar sinh ra khi chạy `mvn clean package`: artifactId-version.jar
     * Ví dụ: ("invoice-engine", "1.2.0") -> "target/invoice-engine-1.2.0.jar"
     *
     * `mvn clean package` làm 2 việc THEO THỨ TỰ: (1) clean = xoá thư mục target cũ;
     * (2) package = biên dịch, chạy test rồi đóng gói thành .jar nằm trong target/.
     */
    public static String jarPath(String artifactId, String version) {
        return "target/" + artifactId + "-" + version + ".jar";
    }

    /**
     * Bài 3 (-D system property): Đọc property "app.region", không có thì dùng defaultRegion.
     * Truyền từ dòng lệnh: mvn test -Dapp.region=apac  (hoặc java -Dapp.region=apac ...)
     * System.getProperty(key, defaultValue): có -D thì lấy giá trị đó, không có thì lấy default.
     */
    public static String readRegionOrDefault(String defaultRegion) {
        return System.getProperty("app.region", defaultRegion);
    }

    /**
     * Bài 4 (trace): Chạy với CHỈ -Dapp.region=apac (không truyền app.tier). Đoạn code gốc:
     *   region = System.getProperty("app.region", "us-east");
     *   tier   = System.getProperty("app.tier", "standard");
     *   print(region + ":" + tier)
     * Method này lấy region/tier theo đúng cách trên và trả "region:tier".
     * Test sẽ tự set/xoá property để kiểm tra: có property thì lấy property, không có thì lấy default.
     */
    public static String regionAndTier() {
        String region = System.getProperty("app.region", "us-east");
        String tier = System.getProperty("app.tier", "standard");
        return region + ":" + tier;
    }

    /**
     * Bài 5 (ThreadLocal): Mỗi thread có BẢN RIÊNG của giá trị. Dùng để giữ traceId của từng request
     * mà các request chạy song song không ghi đè lẫn nhau (biến static thường thì DÙNG CHUNG -> lẫn lộn).
     *
     * Quan trọng: server dùng THREAD POOL (thread được tái sử dụng), nên cuối request phải gọi clear()
     * (remove) trong finally. Không thì request sau đọc nhầm traceId cũ + giữ rác trong bộ nhớ (memory leak).
     */
    public static class RequestContextHolder {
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
