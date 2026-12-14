package javabasic.vidu;

import static javabasic.chay.Chay.vd;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Ví dụ chương 9 – exception. */
public class ViDu09 {

    static double chia(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Mau so phai khac 0");  // TỰ ném
        return a / b;
    }

    // Exception tự định nghĩa – checked vì extends Exception
    static class SoDuKhongDuException extends Exception {
        private final double thieu;
        SoDuKhongDuException(double thieu) { super("Thieu " + thieu); this.thieu = thieu; }
        double getThieu() { return thieu; }
    }

    static double rut(double soDu, double soTien) throws SoDuKhongDuException {  // khai báo: method này có thể ném
        if (soTien > soDu) throw new SoDuKhongDuException(soTien - soDu);
        return soDu - soTien;
    }

    public static void main(String[] args) throws IOException {
        vd("ch09#1", "try / catch / finally");
        try {
            int n = Integer.parseInt("abc");       // ném NumberFormatException
            System.out.println("không in dòng này");
        } catch (NumberFormatException e) {         // bắt đúng loại
            System.out.println("Không phải số: " + e.getMessage());
        } finally {
            System.out.println("dọn dẹp – luôn chạy");
        }

        vd("ch09#3", "throw, throws và exception tự định nghĩa");
        System.out.println("chia(10, 4) = " + chia(10, 4));
        try {
            chia(1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("chia(1, 0) -> " + e.getMessage());
        }
        try {
            System.out.println("rut(100, 30) = " + rut(100, 30));
            rut(100, 250);
        } catch (SoDuKhongDuException e) {
            System.out.println("rut(100, 250) -> " + e.getMessage() + ", getThieu() = " + e.getThieu());
        }

        vd("ch09#4", "try-with-resources");
        Path tam = Files.createTempFile("data", ".txt");
        Files.writeString(tam, "dòng đầu\ndòng hai\n");
        try (var reader = new java.io.BufferedReader(new java.io.FileReader(tam.toFile()))) {
            String dong = reader.readLine();
            System.out.println("đọc được: " + dong);
        }   // reader tự được đóng ở đây
        Files.delete(tam);
    }
}
