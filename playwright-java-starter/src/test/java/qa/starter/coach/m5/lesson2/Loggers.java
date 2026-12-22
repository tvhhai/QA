package qa.starter.coach.m5.lesson2;

/** Đồ giả thay cho core/utils/Loggers. Giống bản thật: failed(...) ném AssertionError ngay (kết thúc test). */
public class Loggers {
    public void passed(String msg) {
        Events.add("passed");
    }

    public void failed(String msg) {
        Events.add("failed");
        throw new AssertionError(msg);
    }

    public void objectPassed(String msg) {
        Events.add("objectPassed");
    }

    public void objectInfo(String msg) {
        Events.add("objectInfo");
    }
}
