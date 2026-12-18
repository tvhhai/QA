package qa.thucchien.utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Log ra console kèm giờ và tên luồng, để đọc được khi chạy song song. */
public final class Log {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private Log() {
    }

    public static void info(String message) {
        print("INFO ", message);
    }

    /** Một bước thao tác trên trang (WebUI gọi tự động). */
    public static void step(String message) {
        print("STEP ", message);
    }

    public static void pass(String message) {
        print("PASS ", message);
    }

    public static void fail(String message) {
        print("FAIL ", message);
    }

    private static void print(String level, String message) {
        System.out.printf("%s [%s] %s %s%n", LocalTime.now().format(TIME), Thread.currentThread().getName(), level, message);
    }
}
