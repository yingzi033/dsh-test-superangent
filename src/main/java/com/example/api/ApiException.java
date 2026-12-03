package com.example.api;

/**
 * 业务异常：表示调用方输入有误，应映射为 HTTP 4xx。
 */
public class ApiException extends RuntimeException {

    private final String code;

    public ApiException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
