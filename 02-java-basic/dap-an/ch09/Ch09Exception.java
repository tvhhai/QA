package javabasic.ch09;

import java.util.List;

/** ĐÁP ÁN chương 9 – thử tự làm trước khi xem! */
public class Ch09Exception {

    public static int parseIntAnToan(String s, int macDinh) {
        try {
            return Integer.parseInt(s); // s == null cũng ném NumberFormatException
        } catch (NumberFormatException e) {
            return macDinh;
        }
    }

    public static double chia(double tu, double mau) {
        if (mau == 0) throw new IllegalArgumentException("Mau so phai khac 0");
        return tu / mau;
    }

    public static class SoDuKhongDuException extends Exception {
        private final double thieu;

        public SoDuKhongDuException(double thieu) {
            super("Thieu " + thieu);
            this.thieu = thieu;
        }

        public double getThieu() {
            return thieu;
        }
    }

    public static double rut(double soDu, double soTien) throws SoDuKhongDuException {
        if (soTien > soDu) throw new SoDuKhongDuException(soTien - soDu);
        return soDu - soTien;
    }

    public static void chayCoDong(List<String> log, boolean nemLoi) {
        log.add("mo");
        try {
            if (nemLoi) throw new IllegalStateException("loi");
            log.add("lam");
        } finally {
            log.add("dong"); // chạy trong MỌI trường hợp
        }
    }
}
