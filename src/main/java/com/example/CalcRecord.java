package com.example;

import java.time.Instant;

/**
 * 一条计算历史记录。
 *
 * @param op        操作符，如 {@code add}、{@code divide}
 * @param a         第一个操作数
 * @param b         第二个操作数
 * @param result    计算结果
 * @param timestamp 计算完成时间
 */
public record CalcRecord(String op, int a, int b, int result, Instant timestamp) {
}
