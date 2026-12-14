package javabasic.ch03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ch03VongLapTest {

    @Test
    @DisplayName("Bai 1: tongTu1DenN")
    void bai1_tong() {
        assertEquals(15, Ch03VongLap.tongTu1DenN(5));
        assertEquals(1, Ch03VongLap.tongTu1DenN(1));
        assertEquals(0, Ch03VongLap.tongTu1DenN(0));
        assertEquals(0, Ch03VongLap.tongTu1DenN(-4));
        assertEquals(5050, Ch03VongLap.tongTu1DenN(100));
    }

    @Test
    @DisplayName("Bai 2: giaiThua")
    void bai2_giaiThua() {
        assertEquals(1L, Ch03VongLap.giaiThua(0));
        assertEquals(1L, Ch03VongLap.giaiThua(1));
        assertEquals(120L, Ch03VongLap.giaiThua(5));
        assertEquals(3628800L, Ch03VongLap.giaiThua(10));
        assertEquals(2432902008176640000L, Ch03VongLap.giaiThua(20));
        assertThrows(IllegalArgumentException.class, () -> Ch03VongLap.giaiThua(-1));
    }

    @Test
    @DisplayName("Bai 3: laSoNguyenTo")
    void bai3_nguyenTo() {
        for (int p : new int[] {2, 3, 5, 7, 11, 13, 97, 7919}) assertTrue(Ch03VongLap.laSoNguyenTo(p), p + " phai la so nguyen to");
        for (int c : new int[] {-5, 0, 1, 4, 9, 15, 100, 7917}) assertFalse(Ch03VongLap.laSoNguyenTo(c), c + " khong phai so nguyen to");
    }

    @Test
    @DisplayName("Bai 4: fizzBuzz")
    void bai4_fizzBuzz() {
        assertEquals("", Ch03VongLap.fizzBuzz(0));
        assertEquals("1", Ch03VongLap.fizzBuzz(1));
        assertEquals("1,2,Fizz,4,Buzz", Ch03VongLap.fizzBuzz(5));
        assertEquals("1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz", Ch03VongLap.fizzBuzz(15));
    }

    @Test
    @DisplayName("Bai 5: tongChuSo")
    void bai5_tongChuSo() {
        assertEquals(15, Ch03VongLap.tongChuSo(12345));
        assertEquals(0, Ch03VongLap.tongChuSo(0));
        assertEquals(9, Ch03VongLap.tongChuSo(9));
        assertEquals(1, Ch03VongLap.tongChuSo(1000));
    }

    @Test
    @DisplayName("Bai 6: fibonacci")
    void bai6_fibonacci() {
        assertEquals(0L, Ch03VongLap.fibonacci(0));
        assertEquals(1L, Ch03VongLap.fibonacci(1));
        assertEquals(1L, Ch03VongLap.fibonacci(2));
        assertEquals(55L, Ch03VongLap.fibonacci(10));
        assertEquals(12586269025L, Ch03VongLap.fibonacci(50));
    }
}
