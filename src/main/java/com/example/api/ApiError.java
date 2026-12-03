package com.example.api;

/**
 * 统一错误响应体。
 *
 * @param error   机器可读的错误码，如 {@code unknown_operator}
 * @param message 面向用户的错误说明
 */
public record ApiError(String error, String message) {
}
