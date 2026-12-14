package javabasic.ch11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import javabasic.ch11.Ch11QuanLyTestCase.QuanLy;
import javabasic.ch11.Ch11QuanLyTestCase.Status;
import javabasic.ch11.Ch11QuanLyTestCase.TestCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch11QuanLyTestCaseTest {

    private QuanLy ql;

    @BeforeEach
    void setUp() {
        ql = new QuanLy();
        ql.them(new TestCase("TC01", "Dang nhap dung", Status.PASS));
        ql.them(new TestCase("TC02", "Dang nhap sai mat khau", Status.FAIL));
        ql.them(new TestCase("TC03", "Quen mat khau", Status.SKIP));
        ql.them(new TestCase("TC04", "Dang xuat", Status.PASS));
    }

    @Test
    @DisplayName("Bai 1: them + soLuong + chong trung id")
    void bai1_them() {
        assertEquals(4, ql.soLuong());
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ql.them(new TestCase("TC01", "trung id", Status.PASS)));
        assertEquals("Trung id: TC01", e.getMessage());
        assertEquals(4, ql.soLuong(), "them that bai thi so luong khong doi");
    }

    @Test
    @DisplayName("Bai 2: timTheoId")
    void bai2_tim() {
        assertEquals("Dang xuat", ql.timTheoId("TC04").orElseThrow().getTen());
        assertTrue(ql.timTheoId("TC99").isEmpty());
    }

    @Test
    @DisplayName("Bai 3: locTheoStatus giu thu tu")
    void bai3_loc() {
        List<TestCase> pass = ql.locTheoStatus(Status.PASS);
        assertEquals(2, pass.size());
        assertEquals("TC01", pass.get(0).getId());
        assertEquals("TC04", pass.get(1).getId());
        assertEquals(1, ql.locTheoStatus(Status.FAIL).size());
    }

    @Test
    @DisplayName("Bai 4: tyLePass")
    void bai4_tyLe() {
        assertEquals(50.0, ql.tyLePass(), 0.0001);
        assertEquals(0.0, new QuanLy().tyLePass(), 0.0001, "danh sach rong khong duoc chia cho 0");
    }

    @Test
    @DisplayName("Bai 5: baoCao")
    void bai5_baoCao() {
        assertEquals("Tong: 4 | PASS: 2 | FAIL: 1 | SKIP: 1 | Ty le PASS: 50.0%", ql.baoCao());
        assertEquals("Tong: 0 | PASS: 0 | FAIL: 0 | SKIP: 0 | Ty le PASS: 0.0%", new QuanLy().baoCao());
    }
}
