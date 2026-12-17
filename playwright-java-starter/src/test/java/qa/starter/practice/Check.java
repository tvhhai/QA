package qa.starter.practice;

import java.util.Objects;

/**
 * Bộ đếm ✓/✗ dùng chung cho các bài luyện có main. KHÔNG cần sửa file này.
 * Mỗi lần gọi check(...) in một dòng: ✓ hoặc ✗, nhãn, mong đợi, thực tế.
 * Hàm bài tập ném lỗi (chưa làm, sai kiểu...) thì ghi ✗ và in tên lỗi, không dừng cả chương trình.
 */
public final class Check {

    private static int passed = 0;
    private static int total = 0;

    private Check() {
    }

    @FunctionalInterface
    public interface Body {
        Object run() throws Exception;
    }

    /** So sánh giá trị mong đợi với giá trị thực tế (dùng Objects.equals, so được cả List, Map, null). */
    public static void eq(String label, Object expected, Body actual) {
        total++;
        Object value;
        try {
            value = actual.run();
        } catch (Throwable e) {
            System.out.printf("✗ %-46s mong đợi=%s | lỗi=%s%n", label, expected, describe(e));
            return;
        }
        boolean ok = Objects.equals(expected, value);
        if (ok) {
            passed++;
        }
        System.out.printf("%s %-46s mong đợi=%s | thực tế=%s%n", ok ? "✓" : "✗", label, expected, value);
    }

    /** Đạt khi đoạn code ném đúng loại ngoại lệ mong đợi. */
    public static void throwsType(String label, Class<? extends Throwable> type, Body body) {
        total++;
        try {
            Object value = body.run();
            String shown = value instanceof int[] arr ? java.util.Arrays.toString(arr) : String.valueOf(value);
            System.out.printf("✗ %-46s mong đợi ném %s | thực tế trả về=%s%n", label, type.getSimpleName(), shown);
        } catch (Throwable e) {
            boolean ok = type.isInstance(e);
            if (ok) {
                passed++;
            }
            System.out.printf("%s %-46s mong đợi ném %s | thực tế ném %s%n", ok ? "✓" : "✗", label,
                    type.getSimpleName(), e.getClass().getSimpleName());
        }
    }

    public static void title(String text) {
        System.out.println();
        System.out.println("--- " + text + " ---");
    }

    public static void summary() {
        System.out.printf("%nKết quả: %d/%d đúng%n", passed, total);
    }

    private static String describe(Throwable e) {
        String msg = e.getMessage();
        if (msg != null && msg.length() > 90) {
            msg = msg.substring(0, 90) + "...";
        }
        return e.getClass().getSimpleName() + (msg == null ? "" : " (" + msg.replace('\n', ' ') + ")");
    }
}
