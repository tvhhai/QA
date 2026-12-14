package coachm1.l06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import coachm1.l06.L06KeThua.BulletExporter;
import coachm1.l06.L06KeThua.CardPaymentProcessor;
import coachm1.l06.L06KeThua.Manager;
import coachm1.l06.L06KeThua.PaymentProcessor;
import coachm1.l06.L06KeThua.StaffMember;
import coachm1.l06.L06KeThua.WalletPaymentProcessor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class L06KeThuaTest {

    @Test
    @DisplayName("Bai 1: Manager = luong cha + bonus (super.calculatePay)")
    void bai1_managerPay() {
        assertEquals(2500.0, new Manager("An", 2000, 500).calculatePay(), 0.0001);
        StaffMember asStaff = new Manager("Binh", 1000, 100); // khai bao la cha, object that la con
        assertEquals(1100.0, asStaff.calculatePay(), 0.0001);
        assertEquals(3000.0, new StaffMember("Chi", 3000).calculatePay(), 0.0001);
    }

    @Test
    @DisplayName("Bai 2: da hinh luc chay")
    void bai2_polymorphism() {
        PaymentProcessor card = new CardPaymentProcessor();
        assertEquals("Card Payment Approved", L06KeThua.pay(card));
        assertEquals("Wallet Payment Approved", L06KeThua.pay(new WalletPaymentProcessor()));
    }

    @Test
    @DisplayName("Bai 3: template method")
    void bai3_templateMethod() {
        assertEquals("REPORT\n- a\n- b", new BulletExporter().export(new String[] {"a", "b"}));
        assertEquals("REPORT", new BulletExporter().export(new String[] {}));
    }
}
