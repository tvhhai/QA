package coachm1.l06;

/**
 * LESSON 6 – Kế thừa, @Override, abstract class, đa hình (polymorphism).
 * Chạy:  mvn test -Dtest=L06KeThuaTest
 */
public class L06KeThua {

    /** Nhân viên thường. (Có sẵn.) */
    public static class StaffMember {
        protected final String name;
        protected final double baseSalary;

        public StaffMember(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public double calculatePay() {
            return baseSalary;
        }
    }

    /**
     * Bài 1: Quản lý = nhân viên + thưởng (bonus). Lương = lương cơ bản của cha + bonus.
     * Ví dụ: new Manager("An", 2000, 500).calculatePay() -> 2500.0
     *
     * Bẫy lớn: trong method override, nếu viết calculatePay() trần thì đó là gọi CHÍNH method con
     * -> đệ quy vô hạn -> StackOverflowError (vẫn compile được!). Muốn lấy kết quả của cha phải viết super.calculatePay().
     */
    public static class Manager extends StaffMember {
        private final double bonus;

        public Manager(String name, double baseSalary, double bonus) {
            super(name, baseSalary);
            this.bonus = bonus;
        }

        @Override
        public double calculatePay() {
            return super.calculatePay() + bonus;
        }
    }

    /** Cổng thanh toán chung. (Có sẵn.) */
    public interface PaymentProcessor {
        String processPayment();
    }

    public static class CardPaymentProcessor implements PaymentProcessor {
        @Override
        public String processPayment() {
            return "Card Payment Approved";
        }
    }

    public static class WalletPaymentProcessor implements PaymentProcessor {
        @Override
        public String processPayment() {
            return "Wallet Payment Approved";
        }
    }

    /**
     * Bài 2 (đa hình lúc chạy): Gọi processor.processPayment() và trả kết quả.
     * PaymentProcessor p = new CardPaymentProcessor(); p.processPayment() -> "Card Payment Approved".
     *
     * Java chọn method theo kiểu THẬT của object (Card), KHÔNG theo kiểu khai báo (PaymentProcessor).
     * Nhờ vậy 1 đoạn code xử lý được mọi loại thanh toán mà không cần if/else từng loại.
     */
    public static String pay(PaymentProcessor processor) {
        return processor.processPayment();
    }

    /**
     * Bài 3 (Template Method): export() viết MỘT lần ở lớp cha: tiêu đề "REPORT", rồi mỗi dòng dữ liệu
     * được định dạng bằng formatRow() (lớp con tự định nghĩa), nối bằng "\n". Ví dụ rows = {"a","b"} với
     * lớp con format thành "- a": kết quả "REPORT\n- a\n- b".
     * Phần chung ở cha (DRY), phần khác nhau ở con (abstract).
     */
    public abstract static class AbstractReportExporter {
        protected abstract String formatRow(String row);

        public final String export(String[] rows) {
            StringBuilder sb = new StringBuilder("REPORT");
            for (String r : rows) {
                sb.append('\n').append(formatRow(r));
            }
            return sb.toString();
        }
    }

    /** Lớp con mẫu: định dạng "- <row>". (Có sẵn.) */
    public static class BulletExporter extends AbstractReportExporter {
        @Override
        protected String formatRow(String row) {
            return "- " + row;
        }
    }
}
