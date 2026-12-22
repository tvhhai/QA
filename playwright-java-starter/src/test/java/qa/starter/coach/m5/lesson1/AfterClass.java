package qa.starter.coach.m5.lesson1;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Đồ giả thay cho org.testng.annotations.AfterClass (project này chưa có TestNG). */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface AfterClass {
    boolean alwaysRun() default false;
}
