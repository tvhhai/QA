package coachm1.l05;

import java.util.ArrayList;
import java.util.List;

/**
 * LESSON 5 – OOP: class, constructor, super(...), đóng gói (encapsulation).
 * Chạy:  mvn test -Dtest=L05OopTest
 */
public class L05Oop {

    /** Tài khoản gốc. Chỉ có constructor 1 tham số, KHÔNG có constructor rỗng. (Có sẵn.) */
    public static class BankAccount {
        private final String ownerName;

        public BankAccount(String ownerName) {
            this.ownerName = ownerName;
        }

        public String getOwnerName() {
            return ownerName;
        }
    }

    /**
     * Bài 1: Tài khoản tiết kiệm, kế thừa BankAccount, thêm lãi suất interestRate.
     *
     * Bẫy: BankAccount không có constructor rỗng nên constructor con PHẢI gọi super(ownerName)
     * và nó phải là DÒNG ĐẦU TIÊN. Quên gọi -> Java tự chèn super() -> lỗi biên dịch.
     */
    public static class SavingsAccount extends BankAccount {
        private double interestRate;

        public SavingsAccount(String ownerName, double interestRate) {
            super(ownerName);
            this.interestRate = interestRate;
        }

        public double getInterestRate() {
            return interestRate;
        }
    }

    /**
     * Bài 3 (đóng gói): Kho hàng. Field stockCount để PRIVATE, chỉ đổi qua deductStock.
     * deductStock(qty): qty <= 0 hoặc qty > stockCount -> throw IllegalArgumentException; hợp lệ thì trừ kho.
     *
     * Nếu để field public thì ai cũng gán được stockCount = -500. Class tự bảo vệ luật của mình = đóng gói.
     */
    public static class Inventory {
        private int stockCount;

        public Inventory(int stockCount) {
            this.stockCount = stockCount;
        }

        public int getStockCount() {
            return stockCount;
        }

        public void deductStock(int qty) {
            if (qty <= 0 || qty > stockCount) {
                throw new IllegalArgumentException("Invalid quantity: " + qty);
            }
            stockCount -= qty;
        }
    }

    /**
     * Bài 4 (defensive copy): Danh sách thành viên.
     * getMembers() phải trả về BẢN SAO, để bên ngoài gọi clear()/add() không phá được list bên trong.
     *
     * Bẫy: "private final List members" – final chỉ khóa THAM CHIẾU (không gán list khác được),
     * KHÔNG khóa nội dung. Trả thẳng members ra ngoài = mở cửa cho người khác sửa.
     * Cách làm: new ArrayList<>(members)  hoặc List.copyOf(members).
     */
    public static class TeamRoster {
        private final List<String> members = new ArrayList<>();

        public void add(String name) {
            members.add(name);
        }

        public List<String> getMembers() {
            return new ArrayList<>(members);
        }
    }
}
