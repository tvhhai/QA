package qa.thucchien.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Đọc cấu hình từ src/main/resources/config.properties.
 * Thứ tự ưu tiên: -Dkey=value trên dòng lệnh > file config.properties.
 * Ví dụ: mvn test -Dheadless=false  -> ConfigReader.headless() trả false.
 */
public final class ConfigReader {

    private static final Properties PROPS = load();

    private ConfigReader() {
    }

    private static Properties load() {
        Properties p = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("Không tìm thấy config.properties trong classpath");
            }
            p.load(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IllegalStateException("Đọc config.properties lỗi", e);
        }
        return p;
    }

    public static String get(String key) {
        String value = System.getProperty(key, PROPS.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Thiếu cấu hình: " + key);
        }
        return value.trim();
    }

    public static String baseUrl() {
        return get("base.url");
    }

    public static String browser() {
        return get("browser");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static double timeoutMs() {
        return Double.parseDouble(get("timeout.ms"));
    }

    public static double slowMoMs() {
        return Double.parseDouble(get("slow.mo.ms"));
    }

    public static boolean traceOnFailure() {
        return Boolean.parseBoolean(get("trace.on.failure"));
    }
}
