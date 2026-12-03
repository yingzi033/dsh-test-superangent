package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("两个正数相加应返回正确结果")
    void addReturnsSum() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    @DisplayName("两数相减应返回正确结果")
    void subtractReturnsDifference() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    @DisplayName("两个正数相乘应返回正确结果")
    void multiplyPositiveNumbersReturnsProduct() {
        assertEquals(12, calculator.multiply(3, 4));
    }

    @Test
    @DisplayName("其中一个因数为 0 时乘积应为 0")
    void multiplyByZeroReturnsZero() {
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    @DisplayName("两个负数相乘应返回正数")
    void multiplyTwoNegativeNumbersReturnsPositiveProduct() {
        assertEquals(12, calculator.multiply(-3, -4));
    }

    @Test
    @DisplayName("两数相除应返回正确结果")
    void divideReturnsQuotient() {
        assertEquals(3, calculator.divide(6, 2));
    }

    @Test
    @DisplayName("除数为 0 时应抛出 IllegalArgumentException")
    void divideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
    }
}
