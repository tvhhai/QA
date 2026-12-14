package javabasic.ch11;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.util.List;
import javabasic.ch11.Ch11QuanLyTestCase.QuanLy;
import javabasic.ch11.Ch11QuanLyTestCase.Status;
import javabasic.ch11.Ch11QuanLyTestCase.TestCase;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch11QuanLyTestCaseChay {

    private QuanLy ql;
    void setUp() {
        ql = new QuanLy();
        ql.them(new TestCase("TC01", "Dang nhap dung", Status.PASS));
        ql.them(new TestCase("TC02", "Dang nhap sai mat khau", Status.FAIL));
        ql.them(new TestCase("TC03", "Quen mat khau", Status.SKIP));
        ql.them(new TestCase("TC04", "Dang xuat", Status.PASS));
    }
    @Chay.Ten("Bai 1: them + soLuong + chong trung id")
    void bai1_them() {
        assertEquals("ql.soLuong()", 4, ql.soLuong());
        IllegalArgumentException e = assertThrows("ném lỗi khi chạy: ql.them(new TestCase(\"TC01\", \"trung id\", Status.PASS))", IllegalArgumentException.class,
                () -> ql.them(new TestCase("TC01", "trung id", Status.PASS)));
        assertEquals("e.getMessage()", "Trung id: TC01", e.getMessage());
        assertEquals("ql.soLuong()", 4, ql.soLuong(), "them that bai thi so luong khong doi");
    }
    @Chay.Ten("Bai 2: timTheoId")
    void bai2_tim() {
        assertEquals("ql.timTheoId(\"TC04\").orElseThrow().getTen()", "Dang xuat", ql.timTheoId("TC04").orElseThrow().getTen());
        assertTrue("ql.timTheoId(\"TC99\").isEmpty()", ql.timTheoId("TC99").isEmpty());
    }
    @Chay.Ten("Bai 3: locTheoStatus giu thu tu")
    void bai3_loc() {
        List<TestCase> pass = ql.locTheoStatus(Status.PASS);
        assertEquals("pass.size()", 2, pass.size());
        assertEquals("pass.get(0).getId()", "TC01", pass.get(0).getId());
        assertEquals("pass.get(1).getId()", "TC04", pass.get(1).getId());
        assertEquals("ql.locTheoStatus(Status.FAIL).size()", 1, ql.locTheoStatus(Status.FAIL).size());
    }
    @Chay.Ten("Bai 4: tyLePass")
    void bai4_tyLe() {
        assertEquals("ql.tyLePass()", 50.0, ql.tyLePass(), 0.0001);
        assertEquals("new QuanLy().tyLePass()", 0.0, new QuanLy().tyLePass(), 0.0001, "danh sach rong khong duoc chia cho 0");
    }
    @Chay.Ten("Bai 5: baoCao")
    void bai5_baoCao() {
        assertEquals("ql.baoCao()", "Tong: 4 | PASS: 2 | FAIL: 1 | SKIP: 1 | Ty le PASS: 50.0%", ql.baoCao());
        assertEquals("new QuanLy().baoCao()", "Tong: 0 | PASS: 0 | FAIL: 0 | SKIP: 0 | Ty le PASS: 0.0%", new QuanLy().baoCao());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch11QuanLyTestCaseChay());
    }
}
