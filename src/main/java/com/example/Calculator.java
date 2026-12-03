package com.example;

/**
 * 一个简单的计算器，当前支持加、减、乘、除四种运算。
 *
 * <p>这个类刻意保持极简，用于验证 agent 能否在既有代码基础上正确扩展功能。
 */
public class Calculator {

    /**
     * 两数相加。
     *
     * @param a 被加数
     * @param b 加数
     * @return 和
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * 两数相减。
     *
     * @param a 被减数
     * @param b 减数
     * @return 差
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * 两数相乘。
     *
     * @param a 被乘数
     * @param b 乘数
     * @return 积
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * 两数相除。
     *
     * @param a 被除数
     * @param b 除数
     * @return 商
     * @throws IllegalArgumentException 当除数为 0 时
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("除数不能为 0");
        }
        return a / b;
    }
}
