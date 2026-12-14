package coachm1.l05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import coachm1.l05.L05Oop.Inventory;
import coachm1.l05.L05Oop.SavingsAccount;
import coachm1.l05.L05Oop.TeamRoster;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L05OopTest {

    @Test
    @DisplayName("Bai 1: SavingsAccount goi super(ownerName)")
    void bai1_ownerName() {
        SavingsAccount acc = new SavingsAccount("Lan", 0.04);
        assertEquals("Lan", acc.getOwnerName());
    }

    @Test
    @DisplayName("Bai 2: getInterestRate")
    void bai2_interestRate() {
        assertEquals(0.04, new SavingsAccount("Lan", 0.04).getInterestRate(), 0.0001);
    }

    @Test
    @DisplayName("Bai 3: deductStock giu luat (dong goi)")
    void bai3_deductStock() {
        Inventory inv = new Inventory(10);
        inv.deductStock(3);
        assertEquals(7, inv.getStockCount());
        assertThrows(IllegalArgumentException.class, () -> inv.deductStock(0));
        assertThrows(IllegalArgumentException.class, () -> inv.deductStock(-1));
        assertThrows(IllegalArgumentException.class, () -> inv.deductStock(8));
        assertEquals(7, inv.getStockCount()); // loi thi kho khong doi
    }

    @Test
    @DisplayName("Bai 4: getMembers tra ban sao (defensive copy)")
    void bai4_defensiveCopy() {
        TeamRoster roster = new TeamRoster();
        roster.add("An");
        roster.add("Binh");
        roster.getMembers().clear(); // ben ngoai co pha cung khong anh huong ben trong
        assertEquals(2, roster.getMembers().size());
    }
}
