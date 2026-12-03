package com.example.api;

import com.example.CalcHistory;
import com.example.CalcRecord;
import com.example.Calculator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

/**
 * 计算接口。
 *
 * <p>所有运算共用一个入口 {@code POST /api/calc}，新增运算只需在 {@code switch} 中
 * 增加一个分支，无需新增 URL。
 */
@RestController
@RequestMapping("/api")
public class CalcController {

    private final Calculator calculator;
    private final CalcHistory history;

    public CalcController(Calculator calculator, CalcHistory history) {
        this.calculator = calculator;
        this.history = history;
    }

    @PostMapping("/calc")
    public CalcResponse calc(@RequestBody CalcRequest request) {
        if (request == null || request.op() == null || request.op().isBlank()) {
            throw new ApiException("missing_operator", "缺少操作符 op");
        }
        if (request.a() == null || request.b() == null) {
            throw new ApiException("missing_operand", "参数 a 和 b 不能为空");
        }

        int result = switch (request.op()) {
            case "add" -> calculator.add(request.a(), request.b());
            case "subtract" -> calculator.subtract(request.a(), request.b());
            case "multiply" -> calculator.multiply(request.a(), request.b());
            case "divide" -> divide(request.a(), request.b());
            default -> throw new ApiException(
                    "unknown_operator", "不支持的操作: " + request.op());
        };

        history.add(new CalcRecord(
                request.op(), request.a(), request.b(), result, Instant.now()));

        return new CalcResponse(request.op(), result);
    }

    /**
     * 两数相除，并把除数为 0 的业务异常转换为 {@code division_by_zero}。
     *
     * <p>{@link Calculator#divide(int, int)} 在除数为 0 时抛出
     * {@link IllegalArgumentException}，若不转换会被兜底处理器当成未预期异常而返回 500。
     */
    private int divide(int a, int b) {
        try {
            return calculator.divide(a, b);
        } catch (IllegalArgumentException e) {
            throw new ApiException("division_by_zero", e.getMessage());
        }
    }
}
