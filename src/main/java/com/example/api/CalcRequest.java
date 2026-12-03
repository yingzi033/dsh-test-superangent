package com.example.api;

/**
 * 计算请求。
 *
 * <p>{@code a}、{@code b} 使用包装类型 {@link Integer}，以便区分「未传」与「传了 0」。
 *
 * @param op 操作符：{@code add}、{@code subtract}、{@code multiply}、{@code divide}
 * @param a  第一个操作数
 * @param b  第二个操作数
 */
public record CalcRequest(String op, Integer a, Integer b) {
}
