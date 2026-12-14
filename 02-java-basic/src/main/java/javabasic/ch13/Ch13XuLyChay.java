package javabasic.ch13;

import javabasic.chay.Chay;
import static javabasic.chay.Chay.*;


import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;

/** Chạy thử chương này: in kết quả code của bạn với dữ liệu mẫu. Không cần sửa file này. */
public class Ch13XuLyChay {
    @Chay.Ten("Bai 1: laEmailHopLe")
    void bai1_email() {
        assertTrue("Ch13XuLy.laEmailHopLe(\"an.nguyen@mail.com\")", Ch13XuLy.laEmailHopLe("an.nguyen@mail.com"));
        assertTrue("Ch13XuLy.laEmailHopLe(\"a+b@x.co.uk\")", Ch13XuLy.laEmailHopLe("a+b@x.co.uk"));
        for (String sai : new String[] {"an@", "@mail.com", "an@mail", "a b@x.com", ""}) {
            assertFalse("Ch13XuLy.laEmailHopLe(sai)", Ch13XuLy.laEmailHopLe(sai), sai);
        }
        assertFalse("Ch13XuLy.laEmailHopLe(null)", Ch13XuLy.laEmailHopLe(null));
    }
    @Chay.Ten("Bai 2: timMaDon")
    void bai2_maDon() {
        assertEquals("Ch13XuLy.timMaDon(\"Don DH0012 va DH0345, loi DH12\")", List.of("DH0012", "DH0345"), Ch13XuLy.timMaDon("Don DH0012 va DH0345, loi DH12"));
        assertEquals("Ch13XuLy.timMaDon(\"khong co ma, DH12345 la sai\")", List.of(), Ch13XuLy.timMaDon("khong co ma, DH12345 la sai"));
        assertEquals("Ch13XuLy.timMaDon(\"(DH0001)\")", List.of("DH0001"), Ch13XuLy.timMaDon("(DH0001)"));
    }
    @Chay.Ten("Bai 3: taoJson (text block)")
    void bai3_json() {
        assertEquals("Ch13XuLy.taoJson(\"An\", 20)", "{\n  \"ten\": \"An\",\n  \"tuoi\": 20\n}\n", Ch13XuLy.taoJson("An", 20));
    }
    @Chay.Ten("Bai 4: soNgayGiua")
    void bai4_soNgay() {
        assertEquals("Ch13XuLy.soNgayGiua(\"2026-01-01\", \"2026-03-01\")", 59, Ch13XuLy.soNgayGiua("2026-01-01", "2026-03-01"));
        assertEquals("Ch13XuLy.soNgayGiua(\"2026-05-05\", \"2026-05-05\")", 0, Ch13XuLy.soNgayGiua("2026-05-05", "2026-05-05"));
        assertEquals("Ch13XuLy.soNgayGiua(\"2026-05-05\", \"2026-05-04\")", -1, Ch13XuLy.soNgayGiua("2026-05-05", "2026-05-04"));
        assertEquals("Ch13XuLy.soNgayGiua(\"2024-01-01\", \"2025-01-01\")", 366, Ch13XuLy.soNgayGiua("2024-01-01", "2025-01-01"));
    }
    @Chay.Ten("Bai 5: thuTrongTuan")
    void bai5_thu() {
        assertEquals("Ch13XuLy.thuTrongTuan(\"2026-12-14\")", "Thu Hai", Ch13XuLy.thuTrongTuan("2026-12-14"));
        assertEquals("Ch13XuLy.thuTrongTuan(\"2026-12-20\")", "Chu Nhat", Ch13XuLy.thuTrongTuan("2026-12-20"));
        assertEquals("Ch13XuLy.thuTrongTuan(\"2026-12-19\")", "Thu Bay", Ch13XuLy.thuTrongTuan("2026-12-19"));
    }
    @Chay.Ten("Bai 6: tongCoVat (BigDecimal)")
    void bai6_vat() {
        assertEquals("Ch13XuLy.tongCoVat(List.of(\"0.1\", \"0.2\"))", new BigDecimal("0.33"), Ch13XuLy.tongCoVat(List.of("0.1", "0.2")));
        assertEquals("Ch13XuLy.tongCoVat(List.of(\"19.99\", \"5.01\"))", new BigDecimal("27.50"), Ch13XuLy.tongCoVat(List.of("19.99", "5.01")));
        assertEquals("Ch13XuLy.tongCoVat(List.of())", new BigDecimal("0.00"), Ch13XuLy.tongCoVat(List.of()));
    }
    @Chay.Ten("Bai 7: ngayTuongLai (LocalDate bat bien)")
    void bai7_ngayTuongLai() {
        assertEquals("Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 11, 10), 3)", "2026-11-13", Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 11, 10), 3));
        assertEquals("Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 12, 30), 2)", "2027-01-01", Ch13XuLy.ngayTuongLai(LocalDate.of(2026, 12, 30), 2));
    }
    @Chay.Ten("Bai 8: cong thang vao ngay 31")
    void bai8_traceCuoiThang() {
        assertEquals("Ch13XuLy.traceCuoiThang()", "2026-01-31 -> 2026-02-28", Ch13XuLy.traceCuoiThang());
    }

    /** Chạy: in kết quả của từng bài ra màn hình. */
    public static void main(String[] args) {
        Chay.chay(new Ch13XuLyChay());
    }
}
