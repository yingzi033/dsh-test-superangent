package com.example.api;

/**
 * 计算成功响应。
 *
 * @param op     实际执行的操作符
 * @param result 计算结果
 */
public record CalcResponse(String op, int result) {
}
