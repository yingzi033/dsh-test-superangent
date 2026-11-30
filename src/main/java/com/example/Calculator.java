package com.example;

/**
 * 一个简单的计算器，当前只支持加减两种运算。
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
}
