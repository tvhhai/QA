package qa.starter.coach.m5.lesson1;

import java.lang.reflect.Field;
import java.util.Properties;

/**
 * M5 Lesson 1, Checkpoint Coding: ConfigReader precedence và đọc REQ/SUITE bằng reflection.
 * KHUNG: điền 2 TODO, chạy Lesson1FrameworkTest, rồi dán vào Coach (nộp code KHÔNG có comment).
 *
 * 1. resolveGlobalSetting(globalProps, key): System.getProperty(key) khác null và không rỗng thì trả nó,
 *    ngược lại trả globalProps.getProperty(key).
 *    -Dheadless=true + file có headless=false -> "true".   Không có -D -> "false".
 * 2. readStaticFieldOrDefault(testClass, fieldName, fallback): testClass.getDeclaredField(fieldName),
 *    field.setAccessible(true), trả (String) field.get(null). Field không có (catch Exception) thì trả fallback.
 *    (TC01AdminAddNewEmployee.class, "REQ", "UNKNOWN") -> "3.1.1"   (..., "NOPE", "UNKNOWN") -> "UNKNOWN"
 */
public class FrameworkBootstrapHelper {
    public static String resolveGlobalSetting(Properties globalProps, String key) {
        // TODO 1: System.getProperty(key) overrides globalProps
        return null;
    }

    public static String readStaticFieldOrDefault(Class<?> testClass, String fieldName, String fallback) {
        // TODO 2: read private static String REQ/SUITE via reflection
        return fallback;
    }
}
