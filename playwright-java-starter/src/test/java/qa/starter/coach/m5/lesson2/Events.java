package qa.starter.coach.m5.lesson2;

import java.util.ArrayList;
import java.util.List;

/** Sổ ghi các lời gọi (click, spinner, passed, failed...) để test kiểm tra thứ tự. Đồ giả cho việc đọc log và Allure. */
public final class Events {
    public static final List<String> LOG = new ArrayList<>();

    private Events() {
    }

    public static void add(String event) {
        LOG.add(event);
    }

    public static void clear() {
        LOG.clear();
    }
}
