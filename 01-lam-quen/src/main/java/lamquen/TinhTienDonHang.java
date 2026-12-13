package lamquen;

/**
 * Code ứng dụng cho BÀI 7: tính số tiền khách phải trả cho một đơn hàng.
 *
 * YÊU CẦU NGHIỆP VỤ (đây là "tài liệu" mà bạn, người test, được nhận):
 *   R1. Tổng tiền hàng phải > 0, nếu không thì báo lỗi (IllegalArgumentException).
 *   R2. Mã giảm giá "GIAM10" (KHÔNG phân biệt chữ hoa/thường) giảm 10% tổng tiền hàng,
 *       nhưng chỉ áp dụng khi tổng tiền hàng >= 200.000, và giảm tối đa 100.000.
 *       Mã khác, hoặc không nhập mã (null) thì không giảm.
 *   R3. Phí giao hàng tính trên số tiền SAU KHI giảm:
 *       từ 500.000 trở lên thì miễn phí, dưới 500.000 thì phí là 30.000.
 *   R4. Số phải trả = (tổng tiền hàng - giảm giá) + phí giao hàng.
 */
public class TinhTienDonHang {

    public static int tinh(int tongTien, String maGiam) {
        if (tongTien <= 0) {                                       // [R1]
            throw new IllegalArgumentException("Tong tien phai > 0");
        }

        int giamGia = 0;
        if ("GIAM10".equalsIgnoreCase(maGiam)) {                   // [R2-hoa-thuong]
            if (tongTien >= 200_000) {                             // [R2-nguong]
                giamGia = Math.min(tongTien / 10, 100_000);        // [R2-tran]
            }
        }

        int sauGiam = tongTien - giamGia;
        int phiGiaoHang = (sauGiam >= 500_000) ? 0 : 30_000;       // [R3]
        return sauGiam + phiGiaoHang;                              // [R4]
    }
}
